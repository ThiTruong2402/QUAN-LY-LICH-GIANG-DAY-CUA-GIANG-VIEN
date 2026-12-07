/* EduManage - main.js */

// Auto-dismiss alerts after 4 seconds
document.addEventListener('DOMContentLoaded', function () {
    setTimeout(function () {
        document.querySelectorAll('.alert.alert-success, .alert.alert-danger').forEach(function (el) {
            var bsAlert = bootstrap.Alert.getOrCreateInstance(el);
            if (bsAlert) bsAlert.close();
        });
    }, 4000);

    // Highlight active sidebar link based on current URL
    var path = window.location.pathname;
    document.querySelectorAll('.sidebar-nav a').forEach(function (link) {
        var href = link.getAttribute('href');
        if (href === path || (href !== '/' && !href.endsWith('/dashboard') && path.startsWith(href))) {
            link.classList.add('active');
        } else if (href && href.endsWith('/dashboard') && path === href) {
            link.classList.add('active');
        }
    });
});
