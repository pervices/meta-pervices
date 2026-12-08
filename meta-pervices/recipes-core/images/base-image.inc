DESCRIPTION = "Base image for Per Vices SDR platforms"
LICENSE = "MIT"
IMAGE_FEATURES:append = " dev-pkgs tools-sdk"
EXTRA_IMAGE_FEATURES:append = " package-management"
inherit core-image
inherit extrausers

##
# REQUIRED
##
IMAGE_INSTALL:append = "\
    base-files \
    bash \
    busybox \
    dtc \
    filesystem \
    i2c-tools \
    init-ifupdown \
    kernel-modules \
    neon \
    vim \
    vim-vimrc \
    watchdog \
    zlib \
    "

IMAGE_INSTALL:append:stratix10 = "\
    unilibrsu-client \
    unilibrsu-lib \
    "

export IMAGE_BASENAME = "sdimage"