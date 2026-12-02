$(call inherit-product, $(SRC_TARGET_DIR)/product/aosp_x86_64.mk)

PRODUCT_NAME := flexo_x86_64
PRODUCT_DEVICE := generic_x86_64
PRODUCT_BRAND := FLEXO
PRODUCT_MODEL := FLEXO OS Emulator
PRODUCT_MANUFACTURER := FLEXO Project

PRODUCT_PACKAGES += FlexoSettings

PRODUCT_PRODUCT_PROPERTIES += \
    ro.flexo.build.flavor=development \
    ro.flexo.device.target=generic_x86_64
