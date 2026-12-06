package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMG {
    public 0Iz A00;
    public 4So A01;
    public adW A02;
    public MHM A03;
    public EnumC4245MHu A04;
    public InterfaceC6707NSb A05;
    public String A06;
    public String A07;
    public String A08;

    public void A00(MHU mhu, Boolean bool) {
        0K2 r3 = this.A00.A5Z("memu_client_interaction_events");
        if (r3.isSampled()) {
            r3.A7o(this.A04, "surface");
            r3.A7o(mhu, "event_type");
            Fv3.A1J(this.A02, r3);
            r3.A9w("session_id", this.A07);
            r3.A9w("bottom_sheet_session_id", this.A06);
            4So r2 = this.A01;
            r3.A9w("thread_type", String.valueOf(r2));
            r3.A7o(this.A03, "thread_type_enum");
            r3.A7o(r2, "thread_type_ls");
            r3.A9w("thread_id", this.A08);
            r3.A7P("is_icebreaker", bool);
            r3.EAs();
        }
    }
}
