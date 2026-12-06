package X;

/* JADX INFO: renamed from: X.MHk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum EnumC4235MHk implements 07b {
    DISMISS_CONSENT("dismiss_consent"),
    DENY_CONSENT("deny_consent"),
    CAMERA_ERROR("camera_error"),
    DISMISS_CAMERA("dismiss_camera"),
    DISMISS_UPLOADING("dismiss_uploading"),
    DISMISS_UPLOAD_SUCCESS("dismiss_upload_success"),
    DISMISS_UPLOAD_FAIL("dismiss_upload_fail"),
    DISMISS_PHOTO_PICKER("dismiss_photo_picker"),
    DISMISS_MEMU_PREVIEW("dismiss_memu_preview");

    public final String mValue;

    EnumC4235MHk(String str) {
        this.mValue = str;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
