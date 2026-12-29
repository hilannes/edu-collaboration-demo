/* 演示数据，全部虚构。学院名、文件名、编号均不对应任何真实单位。 */
(function () {
  'use strict';

  var DEMO_UNIT = 'ys';

  var UNITS = {
    ys: '艺术设计学院',
    zz: '智能制造学院',
    sw: '数字商务学院',
    gh: '城市规划学院',
    hl: '护理学院',
    hj: '环境科学学院',
    ly: '旅游管理学院',
    sp: '食品工程学院'
  };

  var REASONS = ['缺少签字或盖章', '与汇总表不一致', '不是最终版本', '文件无法打开', '其他'];

  var BATCHES = {
    jg: {
      id: 'jg', code: 'JG', title: '校级教学改革项目申报材料', start: '3月2日', end: '3月20日',
      left: '还剩 2 天', open: true,
      units: ['ys', 'zz', 'sw', 'gh', 'hl', 'hj', 'ly', 'sp'],
      items: [
        { id: 'sb', name: '项目申报书', must: true, formats: ['pdf'], hint: 'PDF，负责人签字页完整' },
        { id: 'hz', name: '学院汇总表', must: true, formats: ['xlsx'], hint: 'Excel，项目名称与申报书一致' },
        { id: 'tj', name: '学院推荐意见', must: true, formats: ['pdf'], hint: 'PDF，需加盖学院公章' },
        { id: 'zc', name: '支撑材料', must: false, formats: ['pdf', 'zip'], hint: 'PDF 或 ZIP，没有可以不交' }
      ]
    },
    sf: {
      id: 'sf', code: 'SF', title: '实验教学示范课申报材料', start: '2月10日', end: '2月28日',
      left: '已截止', open: false,
      units: ['ys', 'zz', 'gh', 'hl', 'hj'],
      items: [
        { id: 'sq', name: '示范课申请表', must: true, formats: ['pdf'], hint: 'PDF，需学院负责人签字' },
        { id: 'dg', name: '实验教学大纲', must: true, formats: ['pdf'], hint: 'PDF' }
      ]
    }
  };

  /* 演示学院"电脑里的文件"，供选择文件时使用。afterReturn 表示被退回后才出现的新版本。 */
  var LOCAL_FILES = {
    sb: [
      { name: '艺术设计学院_项目申报书.pdf', size: '2.4 MB' },
      { name: '项目申报书_修改稿.docx', size: '860 KB' }
    ],
    hz: [
      { name: '艺术设计学院_汇总表.xlsx', size: '24 KB' },
      { name: '汇总表拍照.jpg', size: '3.1 MB' }
    ],
    tj: [
      { name: '艺术设计学院_推荐意见.pdf', size: '310 KB', noSeal: true },
      { name: '艺术设计学院_推荐意见_已盖章.pdf', size: '480 KB', afterReturn: true }
    ],
    zc: [
      { name: '艺术设计学院_支撑材料.zip', size: '18.6 MB' }
    ]
  };

  function file(name, size, extra) {
    var f = { name: name, size: size };
    if (extra) { for (var k in extra) { f[k] = extra[k]; } }
    return f;
  }
  function jgFiles(unit, withSupport) {
    var n = UNITS[unit];
    var f = {
      sb: file(n + '_项目申报书.pdf', '2.1 MB'),
      hz: file(n + '_汇总表.xlsx', '22 KB'),
      tj: file(n + '_推荐意见.pdf', '420 KB')
    };
    if (withSupport) { f.zc = file(n + '_支撑材料.zip', '12.3 MB'); }
    return f;
  }
  function allOk(ids) {
    var r = {};
    ids.forEach(function (i) { r[i] = { result: 'ok', carried: true }; });
    return r;
  }
  function log(time, who, text) { return { time: time, who: who, text: text }; }

  function seed() {
    var s = { tick: 0, flags: {}, subs: {} };
    function put(batch, unit, o) {
      s.subs[batch + '-' + unit] = {
        batch: batch, unit: unit, status: o.status, files: o.files || {}, review: o.review || {},
        returns: o.returns || [], urges: o.urges || [], log: o.log || [], code: o.code || ''
      };
    }

    put('jg', 'ys', { status: 'draft' });
    put('jg', 'ly', { status: 'draft' });
    put('jg', 'sp', { status: 'draft', urges: ['3月16日 15:10'], log: [log('3月16日 15:10', '教务审核人', '催办第 1 次')] });

    put('jg', 'zz', {
      status: 'pending', files: jgFiles('zz', true),
      log: [log('3月16日 14:20', '智能制造学院', '预审通过，提交 4 份材料')]
    });
    put('jg', 'sw', {
      status: 'pending', files: jgFiles('sw', false),
      review: allOk(['sb', 'tj']),
      returns: [{ no: 1, time: '3月16日 16:40', items: { hz: { reason: '与汇总表不一致', note: '汇总表第 2 行的项目名称和申报书封面不同，请以申报书为准。', fixed: true } } }],
      log: [
        log('3月15日 09:12', '数字商务学院', '预审通过，提交 3 份材料'),
        log('3月16日 16:40', '教务审核人', '第 1 次退回：学院汇总表'),
        log('3月17日 10:05', '数字商务学院', '补交学院汇总表，重新提交')
      ]
    });
    put('jg', 'gh', {
      status: 'approved', files: jgFiles('gh', true), review: allOk(['sb', 'hz', 'tj', 'zc']),
      log: [
        log('3月12日 11:30', '城市规划学院', '预审通过，提交 4 份材料'),
        log('3月17日 15:25', '教务审核人', '审核通过，文件锁定')
      ]
    });
    put('jg', 'hl', {
      status: 'archived', code: 'JG-DEMO-001', files: jgFiles('hl', false), review: allOk(['sb', 'hz', 'tj']),
      log: [
        log('3月9日 10:02', '护理学院', '预审通过，提交 3 份材料'),
        log('3月10日 14:48', '教务审核人', '审核通过，文件锁定'),
        log('3月11日 09:20', '教务审核人', '归档，编号 JG-DEMO-001')
      ]
    });
    put('jg', 'hj', {
      status: 'returned', files: jgFiles('hj', false),
      review: { hz: { result: 'ok', carried: true }, tj: { result: 'ok', carried: true }, sb: { result: 'back' } },
      returns: [{ no: 1, time: '3月17日 17:05', items: { sb: { reason: '不是最终版本', note: '页眉仍有“讨论稿”字样，请换成定稿。', fixed: false } } }],
      log: [
        log('3月14日 16:33', '环境科学学院', '预审通过，提交 3 份材料'),
        log('3月17日 17:05', '教务审核人', '第 1 次退回：项目申报书')
      ]
    });

    BATCHES.sf.units.forEach(function (u, i) {
      var n = UNITS[u];
      var code = 'SF-DEMO-00' + (i + 1);
      put('sf', u, {
        status: 'archived', code: code,
        files: { sq: file(n + '_示范课申请表.pdf', '640 KB'), dg: file(n + '_实验教学大纲.pdf', '1.2 MB') },
        review: allOk(['sq', 'dg']),
        log: [
          log('2月2' + (i + 1) + '日 10:15', n, '预审通过，提交 2 份材料'),
          log('3月1日 14:0' + i, '教务审核人', '审核通过，文件锁定'),
          log('3月1日 15:0' + i, '教务审核人', '归档，编号 ' + code)
        ]
      });
    });
    return s;
  }

  window.DEMO = {
    DEMO_UNIT: DEMO_UNIT, UNITS: UNITS, REASONS: REASONS, BATCHES: BATCHES,
    LOCAL_FILES: LOCAL_FILES, seed: seed
  };
})();
