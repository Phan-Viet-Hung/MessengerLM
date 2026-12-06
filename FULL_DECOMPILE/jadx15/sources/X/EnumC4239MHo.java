package X;

/* JADX INFO: renamed from: X.MHo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum EnumC4239MHo implements 07b {
    IMPRESSION("impression"),
    PAGE_LOAD_STARTED("page_load_started"),
    PAGE_LOAD_FINISHED("page_load_finished"),
    XMA_REFRESH_STARTED("xma_refresh_started"),
    XMA_REFRESH_FINISHED("xma_refresh_finished"),
    PICK_LOCK_IN_STARTED("pick_lock_in_started"),
    PICK_LOCK_IN_FINISHED("pick_lock_in_finished"),
    PICK_SUBMIT_STARTED("pick_submit_started"),
    PICK_SUBMIT_FINISHED("pick_submit_finished"),
    TAKE_SUBMIT_STARTED("take_submit_started"),
    TAKE_SUBMIT_FINISHED("take_submit_finished"),
    TAKE_SKIPPED("take_skipped"),
    ARENA_LANDING_STARTED("arena_landing_started");

    public final String mValue;

    EnumC4239MHo(String str) {
        this.mValue = str;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
