package X;

/* JADX INFO: renamed from: X.MHh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum EnumC4232MHh implements 07b {
    AI_TASK_IMPRESSION("ai_task_impression"),
    AI_TASK_CLICK("ai_task_click"),
    AI_TASK_CREATED("ai_task_created"),
    /* JADX INFO: Fake field, exist only in values array */
    AI_TASK_DISMISS("ai_task_dismiss"),
    AI_TASK_MUTATION("ai_task_mutation"),
    /* JADX INFO: Fake field, exist only in values array */
    AI_TASK_PREVIEW_FAILURE("ai_task_preview_failure"),
    /* JADX INFO: Fake field, exist only in values array */
    AI_TASK_PREVIEW_SUCCESS("ai_task_preview_success"),
    AI_TASK_BOTTOM_SHEET_CLOSED("ai_task_bottom_sheet_closed"),
    AI_TASK_CREATE("ai_task_create"),
    AI_TASK_BOTTOM_SHEET_OPENED("ai_task_bottom_sheet_opened"),
    AI_TASK_DELETE("ai_task_delete");

    public final String mValue;

    EnumC4232MHh(String str) {
        this.mValue = str;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
