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
    at \
    autoconf \
    avrdude \
    base-files \
    base-passwd \
    bash \
    bc \
    bison \
    boost \
    busybox \
    cmake \
    coreutils \
    cronie \
    cups \
    diffutils \
    dosfstools \
    dtbt \
    dtc \
    e2fsprogs \
    e2fsprogs-resize2fs \
    edac-utils \
    elfutils \
    ethtool \
    file \
    filesystem \
    findutils \
    firmware \
    flashrom \
    fpga \
    fsoverlay \
    fuse \
    g++ \
    gawk \
    gcc \
    gdb \
    gdbserver \
    git \
    glibc \
    gnupg \
    gnutls \
    grep \
    gzip \
    i2c-tools \
    init-ifupdown \
    initscripts \
    iperf3 \
    iproute2 \
    iptables \
    iputils \
    kernel-modules \
    kmod \
    liba52 \
    libftdi \
    libgcrypt \
    libnewt \
    libpam \
    libpcap \
    libudev \
    libusb1 \
    libusb-compat \
    libxml2 \
    logrotate \
    lshw \
    lsof \
    make \
    man \
    memtester \
    minicom \
    mtd-utils \
    neon \
    netbase \
    net-tools \
    nmap \
    ntp \
    ntp-utils \
    nodejs \
    openssh \
    openssh-misc \
    openssh-sftp \
    openssh-sftp-server \
    openssl \
    oprofile \
    orc \
    parted \
    patch \
    pciutils \
    perl \
    picocom \
    polkit \
    python3-core \
    resolvconf \
    rpcbind \
    screen \
    sed \
    setserial \
    shadow \
    sshfs-fuse \
    strace \
    stress \
    stress-ng \
    stressapptest \
    sudo \
    sysfsutils \
    systemd \
    tar \
    tcl \
    tcpdump \
    tmux \
    tzdata \
    udev \
    usbutils \
    useradd \
    useradd-client \
    util-linux \
    valgrind \
    vim \
    vim-vimrc \
    watchdog \
    webserver \
    wget \
    wireshark \
    zlib \
    "

IMAGE_INSTALL:append:stratix10 = "\
    sequencer \
    unilibrsu-client \
    unilibrsu-lib \
    "

CORE_IMAGE_EXTRA_INSTALL:append = "\
    ntp \
    python3-cheetah \
    "

# User passwords match their name but useradd expects us to pass the encrypted pw with the salt and algo.
# Generated using: ``openssl passwd -6 <username>``
ROOT_PASSWORD = "\$6\$EbqwWVj6EMCRjSSU\$EGh3ZVs9a7adWSQX5TwlMU7M0ahEjUPk27KRzIA78tF83htUr8l8Ws4tOVdJIeikanUyoNaH9pnGLZVqKtZPq1"

EXTRA_USER_PARAMS = "\
    usermod -p '${ROOT_PASSWORD}' root; \
    usermod -s /bin/bash root; \
    usermod -a -G dev-grp0 dev0; \
    usermod -a -G cli-grp0 client; \
    "

export IMAGE_BASENAME = "sdimage"