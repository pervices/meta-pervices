FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}-${PV}:"
SRC_URI:append = " file://hostname-crimson \
        file://hostname-cyan \
        file://hostname-chestnut \
        "

do_install:append () {
    rm ${D}${localstatedir}/log
    rm ${D}${localstatedir}/tmp
    install -d -m 1777 ${D}${localstatedir}/tmp
    install -d -m 0755 ${D}${localstatedir}/log
    # base-files gives 755 perms by default so set to 750 here
    # Also need to add the .ssh subfolder here to avoid conflict with useradd
    install -d -m 0750 ${D}/home/root
    # touch ${D}${localstatedir}/log/lastlog
    # chgrp 43 ${D}${localstatedir}/log/lastlog
    # chmod 0644 ${D}${localstatedir}/log/lastlog
    install -m 0644 ${WORKDIR}/hostname-${MACHINE} ${D}${sysconfdir}/hostname
}

