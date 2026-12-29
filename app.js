(function () {
  'use strict';

  var D = window.DEMO;
  var KEY = 'edu-material-demo-v1';
  var DAY = '3月18日';
  var ME = 'jg-' + D.DEMO_UNIT;
  var OFFICE = '教务审核人';

  var STATUS = {
    draft: '待提交', pending: '待审核', returned: '退回修改', approved: '审核通过', archived: '已归档'
  };

  /* ---------- 状态 ---------- */
  var state = load();
  var ui = { filter: 'all', query: '', errors: {}, reviewError: '', codeError: '' };

  function load() {
    try {
      var raw = window.sessionStorage.getItem(KEY);
      if (raw) { return JSON.parse(raw); }
    } catch (e) { /* 浏览器禁用存储时，只在内存里保存 */ }
    return D.seed();
  }
  function save() {
    try { window.sessionStorage.setItem(KEY, JSON.stringify(state)); } catch (e) { /* 同上 */ }
  }

  /* ---------- 工具 ---------- */
  function $(id) { return document.getElementById(id); }
  function esc(v) {
    return String(v == null ? '' : v).replace(/[&<>"']/g, function (c) {
      return { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c];
    });
  }
  function now() {
    state.tick += 1;
    var m = 9 * 60 + 30 + state.tick * 7;
    return DAY + ' ' + ('0' + Math.floor(m / 60) % 24).slice(-2) + ':' + ('0' + m % 60).slice(-2);
  }
  function ext(name) { return name.split('.').pop().toLowerCase(); }
  function batchOf(sub) { return D.BATCHES[sub.batch]; }
  function itemOf(batch, id) { return batch.items.filter(function (i) { return i.id === id; })[0]; }
  function lastReturn(sub) { return sub.returns[sub.returns.length - 1]; }
  function subsOf(batch) { return batch.units.map(function (u) { return state.subs[batch.id + '-' + u]; }); }
  function addLog(sub, who, text) { sub.log.push({ time: now(), who: who, text: text }); }
  function urgedToday(sub) { return sub.urges.some(function (t) { return t.indexOf(DAY) === 0; }); }

  var toastTimer;
  function toast(text) {
    var t = $('toast');
    t.textContent = text;
    t.classList.add('on');
    clearTimeout(toastTimer);
    toastTimer = setTimeout(function () { t.classList.remove('on'); }, 3200);
  }

  function statusTag(sub) {
    var label = sub.status === 'draft' ? '缺交' : STATUS[sub.status];
    return '<span class="st st-' + sub.status + '">' + label + '</span>';
  }

  /* 预审：只查两件事，必交项齐不齐、格式对不对 */
  function precheck(sub) {
    var errors = {};
    batchOf(sub).items.forEach(function (it) {
      var f = sub.files[it.id];
      if (!f) {
        if (it.must) { errors[it.id] = '必交项，还没有选择文件。'; }
      } else if (it.formats.indexOf(ext(f.name)) < 0) {
        errors[it.id] = '格式不符，这一项只接收 ' + it.formats.join('、').toUpperCase() + '。';
      }
    });
    return errors;
  }

  /* ---------- 路由 ---------- */
  function route() {
    var p = (location.hash || '#/').slice(2).split('/');
    return { role: p[0] || 'start', page: p[1] || '', id: p[2] || '' };
  }
  function go(hash) {
    if (location.hash === hash) { render(true); } else { location.hash = hash; }
  }

  /* ---------- 演示路线 ---------- */
  var STEPS = [
    { role: 'office', text: '查看缺交单位并催办', go: '#/office/batch/jg', filter: 'draft',
      tip: '缺交名单由应交单位减去已交单位自动得出。',
      done: function () { return !!state.flags.urged; },
      skip: function (s) { return !state.flags.urged && s.status !== 'draft'; } },
    { role: 'college', text: '按清单逐项选择文件', go: '#/college/submit/jg',
      tip: '可以故意选一个格式不对的文件，看预审怎么提示。',
      done: function (s) { return s.status !== 'draft' || Object.keys(precheck(s)).length === 0; } },
    { role: 'college', text: '通过预审并提交', go: '#/college/submit/jg',
      tip: '必交项不齐或格式不对，都不能提交。',
      done: function (s) { return s.status !== 'draft'; } },
    { role: 'office', text: '逐项审核，退回没盖章的推荐意见', go: '#/office/review/' + ME,
      tip: '先查看文件，再选择符合或退回。',
      done: function (s) { return s.returns.length > 0; },
      skip: function (s) { return !s.returns.length && (s.status === 'approved' || s.status === 'archived'); } },
    { role: 'college', text: '按退回原因补交这一项', go: '#/college/submit/jg',
      tip: '只有被退回的项可以改，其余不用重交。',
      done: function (s) { return s.returns.length > 0 && s.status !== 'returned'; },
      skip: function (s) { return !s.returns.length && (s.status === 'approved' || s.status === 'archived'); } },
    { role: 'office', text: '复核并审核通过', go: '#/office/review/' + ME,
      tip: '上一轮已符合的项会保留结论。',
      done: function (s) { return s.status === 'approved' || s.status === 'archived'; } },
    { role: 'office', text: '编号归档', go: '#/office/review/' + ME,
      tip: '归档后双方都只能查看。',
      done: function (s) { return s.status === 'archived'; } },
    { role: 'office', text: '在档案里查到这份材料', go: '#/office/archive',
      tip: '可以按学院、入口名称或编号搜索。',
      done: function (s) { return s.status === 'archived' && !!state.flags.sawArchive; } }
  ];
  var ROLE = { office: '教务', college: '学院' };

  function currentStep() {
    var s = state.subs[ME];
    for (var i = 0; i < STEPS.length; i++) {
      if (!STEPS[i].done(s) && !(STEPS[i].skip && STEPS[i].skip(s))) { return i; }
    }
    return -1;
  }

  function renderGuide() {
    var r = route();
    var el = $('guide');
    if (r.role === 'start') { el.innerHTML = ''; el.hidden = true; return; }
    el.hidden = false;
    var s = state.subs[ME];
    var cur = currentStep();
    var open = el.querySelector('details') ? el.querySelector('details').open : window.innerWidth > 900;
    var head = cur < 0
      ? '<p class="g-now"><b>八步都走完了</b></p><p class="g-tip">可以重新开始，或者继续处理其他学院的材料。</p>'
      : '<p class="g-now"><span>第 ' + (cur + 1) + ' 步，共 8 步</span><b>' + ROLE[STEPS[cur].role] + '：' + STEPS[cur].text + '</b></p>' +
        '<p class="g-tip">' + STEPS[cur].tip + '</p>' +
        (location.hash === STEPS[cur].go ? '<p class="g-here">就在当前页面操作</p>'
          : '<button class="btn btn-main" data-act="step" data-k="step">前往这一步</button>');
    el.innerHTML = '<div class="g-box">' + head +
      '<details' + (open ? ' open' : '') + '><summary>全部步骤</summary><ol>' +
      STEPS.map(function (st, i) {
        var done = st.done(s);
        var skip = !done && st.skip && st.skip(s);
        var cls = done ? 'done' : skip ? 'skip' : i === cur ? 'cur' : '';
        var note = done ? '已完成' : skip ? '本次未经过' : i === cur ? '当前' : '';
        return '<li class="' + cls + '"' + (i === cur ? ' aria-current="step"' : '') + '><i>' + ROLE[st.role] + '</i>' + st.text +
          (note ? '<span class="sr">，' + note + '</span>' : '') + '</li>';
      }).join('') + '</ol></details>' +
      '<button class="btn btn-text" data-act="reset" data-k="reset">重新开始演示</button></div>';
  }

  /* ---------- 顶栏 ---------- */
  function renderTop() {
    var r = route();
    var nav = '';
    if (r.role !== 'start') {
      var links = r.role === 'office'
        ? [['#/office/batch/jg', '申报进度', r.page === 'batch' || r.page === 'review'], ['#/office/archive', '档案查询', r.page === 'archive']]
        : [['#/college/home', '我的申报', r.page !== 'archive'], ['#/college/archive', '本院档案', r.page === 'archive']];
      nav = '<nav aria-label="页面">' + links.map(function (l) {
        return '<a href="' + l[0] + '"' + (l[2] ? ' aria-current="page"' : '') + '>' + l[1] + '</a>';
      }).join('') + '</nav>' +
        '<div class="roles" role="group" aria-label="切换角色">' +
        '<a href="#/college/home"' + (r.role === 'college' ? ' aria-current="true"' : '') + '>学院联络人</a>' +
        '<a href="#/office/batch/jg"' + (r.role === 'office' ? ' aria-current="true"' : '') + '>教务审核人</a></div>';
    }
    $('top').innerHTML = '<div class="top-in"><a class="brand" href="#/"><b>教务协同管理系统</b><span>材料申报演示</span></a>' + nav + '</div>';
  }

  /* ---------- 页面 ---------- */
  function pageStart() {
    return '<section class="start">' +
      '<h1 tabindex="-1">一批申报材料，<br>从催交到归档</h1>' +
      '<p class="lead">学校要向 8 个学院收一批教改项目材料。你会轮流扮演收材料的教务审核人和交材料的学院联络人，走完整个过程，一共八步。</p>' +
      '<p><button class="btn btn-main btn-lg" data-act="step" data-k="step">' + (currentStep() > 0 ? '继续演示' : '开始演示') + '</button></p>' +
      '<div class="start-roles">' +
      '<a href="#/office/batch/jg"><b>教务审核人</b><span>看谁没交，逐项审核，退回或归档</span></a>' +
      '<a href="#/college/home"><b>学院联络人</b><span>按清单交材料，按退回原因补交</span></a>' +
      '</div></section>';
  }

  var FILTERS = [['all', '全部'], ['draft', '缺交'], ['pending', '待审核'], ['returned', '退回修改'], ['approved', '待归档'], ['archived', '已归档']];

  function pageBatch(id) {
    var b = D.BATCHES[id] || D.BATCHES.jg;
    var subs = subsOf(b);
    var count = {};
    subs.forEach(function (s) { count[s.status] = (count[s.status] || 0) + 1; });
    var missing = count.draft || 0;
    var got = subs.length - missing;
    var list = subs.filter(function (s) { return ui.filter === 'all' || s.status === ui.filter; });
    var canUrge = subs.filter(function (s) { return s.status === 'draft' && !urgedToday(s); });

    return '<div class="tabs" role="group" aria-label="申报入口">' + Object.keys(D.BATCHES).map(function (k) {
      var x = D.BATCHES[k];
      return '<a href="#/office/batch/' + k + '"' + (k === b.id ? ' aria-current="true"' : '') + '>' + x.title + '</a>';
    }).join('') + '</div>' +
      '<h1 tabindex="-1">' + b.title + '</h1>' +
      '<p class="sub">' + b.start + '开放，' + b.end + '截止，' + b.left + '。材料清单共 ' + b.items.length + ' 项，其中必交 ' +
        b.items.filter(function (i) { return i.must; }).length + ' 项。</p>' +
      '<div class="gather"><div class="gather-num"><b>' + got + '</b><span>已交</span><i>/</i><b>' + subs.length + '</b><span>应交</span></div>' +
      '<div class="gather-cells" role="img" aria-label="应交 ' + subs.length + ' 个单位，已交 ' + got + ' 个，缺交 ' + missing + ' 个">' +
      subs.slice().sort(function (x, y) { return ORDER[x.status] - ORDER[y.status]; }).map(function (s) {
        return '<span class="cell c-' + s.status + '"></span>';
      }).join('') + '</div>' +
      (missing ? '<p>还有 <b>' + missing + '</b> 个单位没有提交。</p>' : '<p>应交单位已全部提交。</p>') + '</div>' +
      '<div class="bar"><div class="filters" role="group" aria-label="按状态筛选">' + FILTERS.map(function (f) {
        var n = f[0] === 'all' ? subs.length : (count[f[0]] || 0);
        return '<button data-act="filter" data-v="' + f[0] + '" data-k="f-' + f[0] + '" aria-pressed="' + (ui.filter === f[0]) + '">' + f[1] + ' ' + n + '</button>';
      }).join('') + '</div>' +
      (b.open && missing ? '<button class="btn btn-line" data-act="urge" data-id="" data-k="urge-all"' + (canUrge.length ? '' : ' disabled') + '>' +
        (canUrge.length ? '催办全部缺交单位' : '今天已全部催办') + '</button>' : '') + '</div>' +
      (list.length ? '<table class="ledger"><thead><tr><th scope="col">应交单位</th><th scope="col">状态</th><th scope="col">最近动态</th><th scope="col"><span class="sr">操作</span></th></tr></thead><tbody>' +
      list.map(function (s) { return batchRow(b, s); }).join('') + '</tbody></table>'
        : '<p class="empty">没有处于这个状态的单位。</p>');
  }
  var ORDER = { archived: 0, approved: 1, pending: 2, returned: 3, draft: 4 };

  function batchRow(b, s) {
    var key = s.batch + '-' + s.unit;
    var last = s.log[s.log.length - 1];
    var act;
    if (s.status === 'draft') {
      act = urgedToday(s) ? '<span class="quiet">今天已催办</span>'
        : '<button class="btn btn-line" data-act="urge" data-id="' + key + '" data-k="urge-' + key + '" aria-label="催办' + D.UNITS[s.unit] + '">催办</button>';
    } else {
      var word = s.status === 'pending' ? '审核' : s.status === 'approved' ? '归档' : '查看';
      act = '<a class="btn ' + (s.status === 'pending' || s.status === 'approved' ? 'btn-main' : 'btn-line') + '" href="#/office/review/' + key +
        '" aria-label="' + word + D.UNITS[s.unit] + '的材料">' + word + '</a>';
    }
    return '<tr><th scope="row">' + D.UNITS[s.unit] + '</th><td data-l="状态">' + statusTag(s) + '</td><td data-l="最近动态">' +
      (last ? '<span class="time">' + last.time + '</span> ' + esc(last.text) : '<span class="quiet">还没有任何记录</span>') +
      '</td><td class="act">' + act + '</td></tr>';
  }

  /* 材料袋封面：提交页和审核页共用 */
  function pouch(sub, extra) {
    var b = batchOf(sub);
    var stamp = { returned: '退回修改', approved: '审核通过', archived: '已归档' }[sub.status];
    return '<header class="pouch"><div class="pouch-main"><h1 tabindex="-1">' + b.title + '</h1>' +
      '<dl><div><dt>提交单位</dt><dd>' + D.UNITS[sub.unit] + '</dd></div><div><dt>截止时间</dt><dd>' + b.end + '，' + b.left + '</dd></div>' +
      '<div><dt>当前状态</dt><dd>' + STATUS[sub.status] + '</dd></div>' + (sub.code ? '<div><dt>归档编号</dt><dd>' + esc(sub.code) + '</dd></div>' : '') + '</dl></div>' +
      (stamp ? '<span class="stamp stamp-' + sub.status + '" aria-hidden="true">' + stamp + '</span>' : '') + (extra || '') + '</header>';
  }

  function history(sub) {
    if (!sub.log.length) { return ''; }
    return '<section class="log"><h2>办理记录</h2><ol>' + sub.log.slice().reverse().map(function (l) {
      return '<li><span class="time">' + l.time + '</span><b>' + l.who + '</b><span>' + esc(l.text) + '</span></li>';
    }).join('') + '</ol></section>';
  }

  function returnNote(sub, id) {
    return sub.returns.map(function (r) {
      var x = r.items[id];
      if (!x) { return ''; }
      return '<p class="back' + (x.fixed ? ' fixed' : '') + '"><b>第 ' + r.no + ' 次退回：' + x.reason + '</b>' +
        (x.note ? '<span>' + esc(x.note) + '</span>' : '') + (x.fixed ? '<em>学院已补交新文件</em>' : '') + '</p>';
    }).join('');
  }

  function fileLine(sub, it, controls) {
    var f = sub.files[it.id];
    return '<div class="file"><span class="fname">' + esc(f.name) + '</span><span class="quiet">' + f.size + '</span>' +
      '<button class="btn btn-text" data-act="preview" data-sub="' + sub.batch + '-' + sub.unit + '" data-item="' + it.id + '" data-k="v-' + it.id +
      '" aria-label="查看' + it.name + '">查看</button>' + (controls || '') + '</div>';
  }

  function pageCollegeHome() {
    var unit = D.DEMO_UNIT;
    var todo = state.subs[ME];
    var lastUrge = todo.urges[todo.urges.length - 1];
    var cards = Object.keys(D.BATCHES).map(function (k) {
      var b = D.BATCHES[k];
      var s = state.subs[k + '-' + unit];
      var text = {
        draft: '还没有提交。' + b.end + '截止，' + b.left + '。',
        pending: '已提交，等待教务审核。审核完成前不用做任何事。',
        returned: '有 ' + openReturns(s).length + ' 项需要补正，其余不用重交。',
        approved: '审核通过，等待归档。文件已锁定。',
        archived: '已归档，编号 ' + s.code + '。'
      }[s.status];
      var word = { draft: '去提交', returned: '去补交' }[s.status];
      return '<article class="task"><div><h2>' + b.title + '</h2><p>' + text + '</p></div>' +
        '<span class="st st-' + s.status + '">' + STATUS[s.status] + '</span>' +
        '<a class="btn ' + (word ? 'btn-main' : 'btn-line') + '" href="#/college/submit/' + k + '" aria-label="' + (word || '查看') + '：' + b.title + '">' + (word || '查看') + '</a></article>';
    }).join('');
    return '<h1 tabindex="-1">' + D.UNITS[unit] + '的申报</h1>' +
      '<p class="sub">这里只列出与本学院有关的事项。</p>' +
      (todo.status === 'draft' && lastUrge ? '<p class="notice"><b>教务部门催办</b>' + lastUrge + '：' + urgeText() + '</p>' : '') + cards;
  }
  function urgeText() {
    var b = D.BATCHES.jg;
    return '“' + b.title + '”将于 ' + b.end + ' 截止，贵单位尚未提交，请按材料清单上传。';
  }
  function openReturns(sub) {
    var r = lastReturn(sub);
    if (!r) { return []; }
    return Object.keys(r.items).filter(function (k) { return !r.items[k].fixed; });
  }

  function pageSubmit(bid) {
    var b = D.BATCHES[bid] || D.BATCHES.jg;
    var sub = state.subs[b.id + '-' + D.DEMO_UNIT];
    var draft = sub.status === 'draft';
    var back = sub.status === 'returned';
    var backItems = back ? lastReturn(sub).items : {};
    var musts = b.items.filter(function (i) { return i.must; });
    var have = musts.filter(function (i) { return sub.files[i.id]; }).length;

    var intro = '';
    if (back) {
      var left = openReturns(sub).length;
      intro = '<p class="notice notice-red"><b>' + (left ? '有 ' + left + ' 项需要补正' : '退回的项都已更换') + '</b>' +
        (left ? '其余 ' + (Object.keys(sub.files).length - Object.keys(backItems).length) + ' 项已符合要求，不用重交。' : '确认无误后重新提交。') + '</p>';
    }

    var rows = b.items.map(function (it, i) {
      var f = sub.files[it.id];
      var editable = draft || (back && backItems[it.id]);
      var body;
      if (f) {
        var ctl = '';
        if (editable) {
          ctl = '<button class="btn btn-text" data-act="pick" data-item="' + it.id + '" data-k="p-' + it.id + '" aria-label="更换' + it.name + '">更换</button>';
          if (draft) { ctl += '<button class="btn btn-text" data-act="drop" data-item="' + it.id + '" data-k="d-' + it.id + '" aria-label="移除' + it.name + '">移除</button>'; }
        }
        body = fileLine(sub, it, ctl);
      } else {
        body = editable ? '<button class="btn btn-line" data-act="pick" data-item="' + it.id + '" data-k="p-' + it.id + '" aria-label="为' + it.name + '选择文件">选择文件</button>'
          : '<span class="quiet">未提交</span>';
      }
      var state2 = back && !backItems[it.id] && f ? '<span class="okmark">已符合</span>' : '';
      return '<li class="' + (ui.errors[it.id] ? 'bad' : back && backItems[it.id] && !backItems[it.id].fixed ? 'bad' : '') + '">' +
        '<div class="it-head"><span class="no">' + (i + 1) + '</span><h3>' + it.name + '</h3><span class="req">' + (it.must ? '必交' : '选交') + '</span>' + state2 + '</div>' +
        '<p class="hint">' + it.hint + '</p>' + returnNote(sub, it.id) + body +
        (ui.errors[it.id] ? '<p class="err" role="alert">' + ui.errors[it.id] + '</p>' : '') + '</li>';
    }).join('');

    var action = '';
    if (draft) {
      action = '<div class="actions"><span>必交 ' + musts.length + ' 项，已选 ' + have + ' 项</span>' +
        '<button class="btn btn-text" data-act="fill" data-k="fill">放入示例文件</button>' +
        '<button class="btn btn-main" data-act="submit" data-k="submit">预审并提交</button></div>';
    } else if (back) {
      var rest = openReturns(sub).length;
      action = '<div class="actions"><span>' + (rest ? '还有 ' + rest + ' 项没有补交' : '可以重新提交') + '</span>' +
        '<button class="btn btn-main" data-act="resubmit" data-k="submit"' + (rest ? ' disabled' : '') + '>重新提交</button></div>';
    } else {
      var t = { pending: '已提交，等待教务审核。', approved: '审核通过，文件已锁定，等待归档。', archived: '已归档，仅供查看。' }[sub.status];
      action = '<p class="notice">' + t + '</p>';
    }
    return '<p class="crumb"><a href="#/college/home">我的申报</a></p>' + pouch(sub) + intro +
      '<section><h2 class="list-title">材料清单</h2><ol class="items">' + rows + '</ol></section>' + action + history(sub);
  }

  function pageReview(key) {
    var sub = state.subs[key];
    if (!sub) { return '<h1 tabindex="-1">没有找到这份材料</h1><p><a href="#/office/batch/jg">返回申报进度</a></p>'; }
    var b = batchOf(sub);
    var pending = sub.status === 'pending';
    var crumb = '<p class="crumb"><a href="#/office/batch/' + b.id + '">申报进度</a></p>';
    if (sub.status === 'draft') {
      return crumb + pouch(sub) + '<p class="notice">这个单位还没有提交材料。可以先切换到学院联络人提交，或者返回列表催办。</p>' + history(sub);
    }
    var ids = b.items.filter(function (i) { return sub.files[i.id]; });
    var undecided = 0, backs = 0;

    var rows = b.items.map(function (it, i) {
      var f = sub.files[it.id];
      var r = sub.review[it.id] || {};
      var ctl = '';
      if (f && pending) {
        if (!r.result) { undecided++; }
        if (r.result === 'back') { backs++; }
        ctl = '<fieldset class="judge"><legend class="sr">' + it.name + '的审核结论</legend>' +
          '<label><input type="radio" name="j-' + it.id + '" value="ok" data-item="' + it.id + '" data-k="ok-' + it.id + '"' + (r.result === 'ok' ? ' checked' : '') + '><span>符合</span></label>' +
          '<label><input type="radio" name="j-' + it.id + '" value="back" data-item="' + it.id + '" data-k="bk-' + it.id + '"' + (r.result === 'back' ? ' checked' : '') + '><span>退回</span></label>' +
          (r.carried && r.result === 'ok' ? '<em>上一轮已符合</em>' : '') + '</fieldset>';
        if (r.result === 'back') {
          ctl += '<div class="why"><label>退回原因<select data-reason="' + it.id + '" data-k="r-' + it.id + '"><option value="">请选择</option>' +
            D.REASONS.map(function (x) { return '<option' + (r.reason === x ? ' selected' : '') + '>' + x + '</option>'; }).join('') + '</select></label>' +
            '<label>补充说明<textarea rows="2" maxlength="120" data-note="' + it.id + '" data-k="n-' + it.id + '" placeholder="写清楚要改哪里，例如第几页、缺什么">' + esc(r.note) + '</textarea></label></div>';
        }
      }
      return '<li class="' + (r.result === 'back' ? 'bad' : '') + '"><div class="it-head"><span class="no">' + (i + 1) + '</span><h3>' + it.name + '</h3><span class="req">' + (it.must ? '必交' : '选交') + '</span></div>' +
        '<p class="hint">' + it.hint + '</p>' + returnNote(sub, it.id) + (f ? fileLine(sub, it) : '<span class="quiet">未提交，选交项不影响审核</span>') + ctl + '</li>';
    }).join('');

    var action = '';
    if (pending) {
      var say = undecided ? '还有 ' + undecided + ' 项没有结论' : backs ? '将退回 ' + backs + ' 项，其余保留结论' : ids.length + ' 项全部符合';
      action = (ui.reviewError ? '<p class="err" role="alert">' + ui.reviewError + '</p>' : '') + '<div class="actions"><span>' + say + '</span>' +
        (backs ? '<button class="btn btn-red" data-act="return" data-k="decide"' + (undecided ? ' disabled' : '') + '>退回 ' + backs + ' 项</button>'
          : '<button class="btn btn-main" data-act="approve" data-k="decide"' + (undecided ? ' disabled' : '') + '>审核通过</button>') + '</div>';
    } else if (sub.status === 'returned') {
      action = '<p class="notice">已退回，等待学院补交。学院补齐全部退回项之后，会重新出现在待审核里。</p>';
    } else if (sub.status === 'approved') {
      action = '<div class="actions archive-form"><label>归档编号<input id="code" type="text" maxlength="30" value="' + nextCode(b) + '" data-k="code"' + (ui.codeError ? ' aria-invalid="true"' : '') + '></label>' +
        '<button class="btn btn-main" data-act="archive" data-k="decide">归档</button></div>' +
        (ui.codeError ? '<p class="err" role="alert">' + ui.codeError + '</p>' : '<p class="hint">编号按入口顺延生成，可以修改。归档后双方都只能查看。</p>');
    } else {
      action = '<p class="notice">已归档，编号 ' + esc(sub.code) + '。可以在<a href="#/office/archive">档案查询</a>里找到。</p>';
    }
    return crumb + pouch(sub) + '<section><h2 class="list-title">逐项审核</h2><ol class="items">' + rows + '</ol></section>' + action + history(sub);
  }

  function allCodes() {
    return Object.keys(state.subs).map(function (k) { return state.subs[k].code; }).filter(Boolean);
  }
  function nextCode(b) {
    var codes = allCodes(), n = 1, c;
    do { c = b.code + '-DEMO-' + ('00' + n).slice(-3); n++; } while (codes.indexOf(c) >= 0);
    return c;
  }

  function pageArchive(role) {
    var all = Object.keys(state.subs).map(function (k) { return state.subs[k]; }).filter(function (s) {
      return s.status === 'archived' && (role === 'office' || s.unit === D.DEMO_UNIT);
    });
    var q = ui.query.trim().toLowerCase();
    var list = all.filter(function (s) {
      return !q || (D.UNITS[s.unit] + batchOf(s).title + s.code).toLowerCase().indexOf(q) >= 0;
    });
    if (role === 'office' && state.subs[ME].status === 'archived' && !state.flags.sawArchive) { state.flags.sawArchive = true; save(); }
    return '<h1 tabindex="-1">' + (role === 'office' ? '档案查询' : '本院档案') + '</h1>' +
      '<p class="sub">材料归档后自动出现在这里，不需要重复登记。</p>' +
      '<div class="search"><label for="q">搜索学院、入口名称或编号</label><input id="q" type="search" value="' + esc(ui.query) + '" data-k="q" autocomplete="off"></div>' +
      '<div id="arch">' + archiveList(list, role) + '</div>';
  }
  function archiveList(list, role) {
    if (!list.length) { return '<p class="empty">没有符合条件的档案。换一个关键词试试。</p>'; }
    return '<p class="quiet" id="arch-n">共 ' + list.length + ' 份</p><table class="ledger"><thead><tr><th scope="col">归档编号</th><th scope="col">申报入口</th><th scope="col">提交单位</th><th scope="col">文件数</th><th scope="col"><span class="sr">操作</span></th></tr></thead><tbody>' +
      list.map(function (s) {
        var href = role === 'office' ? '#/office/review/' + s.batch + '-' + s.unit : '#/college/submit/' + s.batch;
        return '<tr' + (s === state.subs[ME] ? ' class="mine"' : '') + '><th scope="row">' + esc(s.code) + '</th><td data-l="申报入口">' + batchOf(s).title + '</td><td data-l="提交单位">' + D.UNITS[s.unit] +
          '</td><td data-l="文件数">' + Object.keys(s.files).length + '</td><td class="act"><a class="btn btn-line" href="' + href + '" aria-label="查看' + esc(s.code) + '">查看</a></td></tr>';
      }).join('') + '</tbody></table>';
  }

  /* ---------- 渲染 ---------- */
  function render(moveFocus) {
    var r = route();
    var active = document.activeElement && document.activeElement.getAttribute ? document.activeElement.getAttribute('data-k') : null;
    var html;
    if (r.role === 'office') {
      html = r.page === 'review' ? pageReview(r.id) : r.page === 'archive' ? pageArchive('office') : pageBatch(r.id || 'jg');
    } else if (r.role === 'college') {
      html = r.page === 'submit' ? pageSubmit(r.id) : r.page === 'archive' ? pageArchive('college') : pageCollegeHome();
    } else { html = pageStart(); }
    document.body.setAttribute('data-role', r.role);
    $('main').innerHTML = html;
    renderTop();
    renderGuide();
    if (moveFocus) {
      window.scrollTo(0, 0);
      var h = $('main').querySelector('h1');
      if (h) { h.focus({ preventScroll: true }); }
    } else if (active) {
      var el = document.querySelector('[data-k="' + active + '"]');
      if (el && !el.disabled) { el.focus({ preventScroll: true }); }
    }
  }

  /* ---------- 弹窗 ---------- */
  var dlg = $('dlg');
  var opener = null;
  function openDialog(html) {
    opener = document.activeElement && document.activeElement.getAttribute('data-k');
    dlg.innerHTML = html;
    if (dlg.showModal) { dlg.showModal(); } else { dlg.setAttribute('open', ''); }
  }
  function closeDialog() {
    if (dlg.close && dlg.open) { dlg.close(); } else { dlg.removeAttribute('open'); afterClose(); }
  }
  function afterClose() {
    var el = opener && document.querySelector('[data-k="' + opener + '"]');
    if (el && !el.disabled) { el.focus({ preventScroll: true }); }
    opener = null;
  }
  dlg.addEventListener('close', afterClose);
  dlg.addEventListener('click', function (e) { if (e.target === dlg) { closeDialog(); } });

  function pickDialog(id) {
    var sub = state.subs[ME];
    var it = itemOf(D.BATCHES.jg, id);
    var files = D.LOCAL_FILES[id].filter(function (f) { return !f.afterReturn || sub.status === 'returned'; });
    openDialog('<h2 id="dlg-title">选择“' + it.name + '”</h2><p class="hint">' + it.hint + '。以下是演示用的示例文件，不会读取你的电脑。</p><ul class="pick">' +
      files.map(function (f, i) {
        var cur = sub.files[id] && sub.files[id].name === f.name;
        return '<li><button data-act="choose" data-item="' + id + '" data-i="' + D.LOCAL_FILES[id].indexOf(f) + '"' + (cur ? ' disabled' : '') + '><b>' + f.name + '</b><span>' + (cur ? '当前文件' : f.size) + '</span></button></li>';
      }).join('') + '</ul><div class="dlg-act"><button class="btn btn-text" data-act="close">取消</button></div>');
  }

  function urgeDialog(id) {
    var b = D.BATCHES[route().id] || D.BATCHES.jg;
    var keys = id ? [id] : subsOf(b).filter(function (s) { return s.status === 'draft' && !urgedToday(s); }).map(function (s) { return s.batch + '-' + s.unit; });
    openDialog('<h2 id="dlg-title">催办 ' + keys.length + ' 个单位</h2><p>' + keys.map(function (k) { return D.UNITS[state.subs[k].unit]; }).join('、') + '</p>' +
      '<blockquote>' + urgeText() + '</blockquote><p class="hint">同一单位一天只能催办一次。演示版只登记催办记录，不会发送消息。</p>' +
      '<div class="dlg-act"><button class="btn btn-text" data-act="close">取消</button><button class="btn btn-main" data-act="urge-ok" data-ids="' + keys.join(',') + '">确认催办</button></div>');
  }

  function previewDialog(key, id) {
    var sub = state.subs[key];
    var it = itemOf(batchOf(sub), id);
    var f = sub.files[id];
    var unit = D.UNITS[sub.unit];
    var type = ext(f.name);
    var body;
    if (type === 'xlsx') {
      body = '<table><thead><tr><th>序号</th><th>项目名称</th><th>类别</th></tr></thead><tbody><tr><td>1</td><td>示例项目甲</td><td>重点</td></tr><tr><td>2</td><td>示例项目乙</td><td>一般</td></tr></tbody></table><p class="cap">项目名称与申报书一致。</p>';
    } else if (type === 'zip') {
      body = '<ul><li>01_调研报告.pdf</li><li>02_课程照片.pdf</li><li>03_学生作品.pdf</li></ul><p class="cap">压缩包内 3 个文件。</p>';
    } else if (type === 'jpg' || type === 'docx') {
      body = '<p class="cap">这个格式不在接收范围内，提交时预审不会通过。</p>';
    } else {
      var needSeal = /公章/.test(it.hint);
      var needSign = /签字/.test(it.hint);
      body = '<i></i><i></i><i class="s"></i><i></i><i class="m"></i>' +
        (needSeal ? '<div class="seal-row"><span>学院公章</span>' + (f.noSeal ? '<b class="noseal">此处空白</b>' : '<b class="seal">示例章</b>') + '</div>' : '') +
        (needSign ? '<div class="seal-row"><span>负责人签字</span><b class="sign">已签字</b></div>' : '');
      if (f.noSeal) { body += '<p class="cap">落款处没有学院公章。</p>'; }
    }
    openDialog('<h2 id="dlg-title">' + esc(f.name) + '</h2><div class="sheet"><h3>' + it.name + '</h3><p class="from">' + unit + '</p>' + body + '</div>' +
      '<div class="dlg-act"><button class="btn btn-line" data-act="close">关闭</button></div>');
  }

  /* ---------- 操作 ---------- */
  var ACT = {
    step: function () {
      var i = currentStep();
      if (i < 0) { return; }
      ui.filter = STEPS[i].filter || 'all';
      ui.query = '';
      go(STEPS[i].go);
    },
    reset: function () {
      state = D.seed();
      ui = { filter: 'all', query: '', errors: {}, reviewError: '', codeError: '' };
      save();
      go('#/');
      toast('已恢复到初始数据');
    },
    filter: function (el) { ui.filter = el.dataset.v; render(); },
    close: closeDialog,
    urge: function (el) { urgeDialog(el.dataset.id); },
    'urge-ok': function (el) {
      var ids = el.dataset.ids.split(',');
      ids.forEach(function (k) {
        var s = state.subs[k];
        addLog(s, OFFICE, '催办第 ' + (s.urges.length + 1) + ' 次');
        s.urges.push(s.log[s.log.length - 1].time);
      });
      state.flags.urged = true;
      save();
      render();
      closeDialog();
      toast('已登记 ' + ids.length + ' 个单位的催办');
    },
    pick: function (el) { pickDialog(el.dataset.item); },
    choose: function (el) {
      var sub = state.subs[ME];
      var id = el.dataset.item;
      var f = D.LOCAL_FILES[id][+el.dataset.i];
      sub.files[id] = { name: f.name, size: f.size, noSeal: !!f.noSeal };
      delete ui.errors[id];
      var bad = itemOf(D.BATCHES.jg, id).formats.indexOf(ext(f.name)) < 0;
      if (sub.status === 'returned') { lastReturn(sub).items[id].fixed = !bad; }
      if (bad) { ui.errors[id] = precheck(sub)[id]; }
      save();
      render();
      closeDialog();
    },
    drop: function (el) {
      delete state.subs[ME].files[el.dataset.item];
      delete ui.errors[el.dataset.item];
      save();
      render();
    },
    fill: function () {
      var sub = state.subs[ME];
      Object.keys(D.LOCAL_FILES).forEach(function (id) {
        var f = D.LOCAL_FILES[id][0];
        sub.files[id] = { name: f.name, size: f.size, noSeal: !!f.noSeal };
      });
      ui.errors = {};
      save();
      render();
    },
    submit: function () {
      var sub = state.subs[ME];
      ui.errors = precheck(sub);
      var n = Object.keys(ui.errors).length;
      if (n) {
        render();
        toast('预审没有通过，有 ' + n + ' 项需要处理');
        return;
      }
      sub.status = 'pending';
      sub.review = {};
      addLog(sub, D.UNITS[sub.unit], '预审通过，提交 ' + Object.keys(sub.files).length + ' 份材料');
      save();
      render(true);
      toast('预审通过，已提交');
    },
    resubmit: function () {
      var sub = state.subs[ME];
      if (openReturns(sub).length) { return; }
      ui.errors = precheck(sub);
      if (Object.keys(ui.errors).length) { render(); return; }
      var ids = Object.keys(lastReturn(sub).items);
      ids.forEach(function (id) { delete sub.review[id]; });
      sub.status = 'pending';
      addLog(sub, D.UNITS[sub.unit], '补交' + ids.map(function (i) { return itemOf(batchOf(sub), i).name; }).join('、') + '，重新提交');
      save();
      render(true);
      toast('已重新提交');
    },
    preview: function (el) { previewDialog(el.dataset.sub, el.dataset.item); },
    'return': function () {
      var sub = state.subs[route().id];
      var b = batchOf(sub);
      var ids = b.items.map(function (i) { return i.id; }).filter(function (i) { return (sub.review[i] || {}).result === 'back'; });
      var lack = ids.filter(function (i) { return !sub.review[i].reason || (sub.review[i].reason === '其他' && !(sub.review[i].note || '').trim()); });
      if (lack.length) {
        ui.reviewError = '“' + itemOf(b, lack[0]).name + '”' + (sub.review[lack[0]].reason ? '选了“其他”，请写明具体问题。' : '还没有选择退回原因。');
        render();
        return;
      }
      var items = {};
      ids.forEach(function (i) { items[i] = { reason: sub.review[i].reason, note: (sub.review[i].note || '').trim(), fixed: false }; });
      var no = sub.returns.length + 1;
      addLog(sub, OFFICE, '第 ' + no + ' 次退回：' + ids.map(function (i) { return itemOf(b, i).name; }).join('、'));
      sub.returns.push({ no: no, time: sub.log[sub.log.length - 1].time, items: items });
      b.items.forEach(function (i) {
        var r = sub.review[i.id];
        if (r && r.result === 'ok') { r.carried = true; }
      });
      sub.status = 'returned';
      ui.reviewError = '';
      save();
      render(true);
      toast('已退回 ' + ids.length + ' 项');
    },
    approve: function () {
      var sub = state.subs[route().id];
      sub.status = 'approved';
      addLog(sub, OFFICE, '审核通过，文件锁定');
      ui.reviewError = '';
      save();
      render(true);
      toast('审核通过，文件已锁定');
    },
    archive: function () {
      var sub = state.subs[route().id];
      var code = $('code').value.trim();
      ui.codeError = !code ? '请填写归档编号。' : allCodes().indexOf(code) >= 0 ? '编号 ' + esc(code) + ' 已被使用，请换一个。' : '';
      if (ui.codeError) { render(); return; }
      sub.status = 'archived';
      sub.code = code;
      addLog(sub, OFFICE, '归档，编号 ' + code);
      save();
      render(true);
      toast('已归档');
    }
  };

  document.addEventListener('click', function (e) {
    var el = e.target.closest ? e.target.closest('[data-act]') : null;
    if (el && !el.disabled && ACT[el.dataset.act]) { ACT[el.dataset.act](el); }
  });
  document.addEventListener('change', function (e) {
    var t = e.target;
    if (t.type === 'radio' && t.dataset.item) {
      var sub = state.subs[route().id];
      var old = sub.review[t.dataset.item] || {};
      sub.review[t.dataset.item] = { result: t.value, reason: old.reason || '', note: old.note || '' };
      ui.reviewError = '';
      save();
      render();
    } else if (t.dataset && t.dataset.reason) {
      state.subs[route().id].review[t.dataset.reason].reason = t.value;
      ui.reviewError = '';
      save();
      render();
    }
  });
  document.addEventListener('input', function (e) {
    var t = e.target;
    if (t.dataset && t.dataset.note) {
      state.subs[route().id].review[t.dataset.note].note = t.value;
      save();
    } else if (t.id === 'q') {
      ui.query = t.value;
      var box = document.createElement('div');
      box.innerHTML = pageArchive(route().role);
      $('arch').innerHTML = box.querySelector('#arch').innerHTML;
    }
  });
  window.addEventListener('hashchange', function () {
    ui.errors = {}; ui.reviewError = ''; ui.codeError = '';
    render(true);
  });

  render();
})();
