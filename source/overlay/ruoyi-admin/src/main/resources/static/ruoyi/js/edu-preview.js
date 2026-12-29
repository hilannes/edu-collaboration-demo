/**
 * 教务材料统一查看与下载。
 * 只处理系统上传目录里的文件，也就是以 /profile/ 开头的地址，访问前由框架校验登录状态。
 */
function eduPreview(fileUrl) {
    if (!fileUrl) {
        $.modal.alertWarning("暂无可查看文件。");
        return;
    }
    window.open(ctx + fileUrl.replace(/^\//, ""), "_blank");
}

function eduDownload(fileUrl) {
    if (!fileUrl) {
        $.modal.alertWarning("暂无可下载文件。");
        return;
    }
    if (fileUrl.indexOf("/profile/") >= 0) {
        location.href = ctx + "common/download/resource?resource=" + encodeURIComponent(fileUrl.substring(fileUrl.indexOf("/profile/")));
    } else {
        eduPreview(fileUrl);
    }
}
