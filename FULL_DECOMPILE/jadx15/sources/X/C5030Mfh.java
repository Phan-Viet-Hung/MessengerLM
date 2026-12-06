package X;

/* JADX INFO: renamed from: X.Mfh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5030Mfh {
    public 0Iz A00;
    public C4756Mb8 A01;
    public C5175MiF A02;

    public static final void A00(EnumC4224MGz enumC4224MGz, EnumC4236MHl enumC4236MHl, EnumC4232MHh enumC4232MHh, EnumC4233MHi enumC4233MHi, EnumC4234MHj enumC4234MHj, C5030Mfh c5030Mfh, String str, String str2, String str3, String str4) {
        2Or r2;
        C5175MiF c5175MiF = c5030Mfh.A02;
        boolean z = c5175MiF.A0G;
        0Iz r3 = c5030Mfh.A00;
        if (z) {
            r2 = new 2Or(r3.A5Z("instagram_direct_ai_task_client_event"), 144);
            if (!((0dB) r2).A00.isSampled()) {
                return;
            }
            r2.A0B(enumC4232MHh, "event");
            r2.A0B(EnumC4224MGz.TASKS, "task_name");
            if (str4 == null) {
                str4 = c5175MiF.A01();
            }
            r2.A0F("thread_id", str4);
            r2.A0B(5iX.A0D, "thread_type");
            r2.A0B(enumC4233MHi, "surface_type");
            r2.A0B(enumC4236MHl, "entrypoint_type");
            r2.A0B(enumC4234MHj, "target_area");
        } else {
            r2 = new 2Or(r3.A5Z(4HV.A00(152)), 175);
            if (!((0dB) r2).A00.isSampled()) {
                return;
            }
            r2.A0B(enumC4232MHh, "event");
            r2.A0B(enumC4224MGz, "task_name");
            if (str4 == null) {
                str4 = c5175MiF.A01();
            }
            r2.A0E(18j.A00(221), 18l.A0Z(str4));
            r2.A0B(enumC4233MHi, "surface_type");
            r2.A0B(enumC4236MHl, "entrypoint_type");
            r2.A0B(enumC4234MHj, "target_area");
            r2.A0F("ai_task_frequency", str2);
            r2.A0F("prompt_text", str3);
            r2.A0E("task_id", (str == null || str.length() == 0) ? null : 18l.A0Z(str));
        }
        r2.EAs();
    }

    public static final void A01(EnumC4236MHl enumC4236MHl, EnumC4232MHh enumC4232MHh, EnumC4234MHj enumC4234MHj, C5030Mfh c5030Mfh) {
        A00(EnumC4224MGz.TASKS, enumC4236MHl, enumC4232MHh, EnumC4233MHi.BOTTOM_SHEET, enumC4234MHj, c5030Mfh, null, null, null, null);
    }
}
