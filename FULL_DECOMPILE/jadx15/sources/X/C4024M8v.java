package X;

/* JADX INFO: renamed from: X.M8v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4024M8v extends AbstractC4025M8w {
    public static final C4546MTx A06 = new C4546MTx();
    public C5088Mgn A00;
    public MXF A01;
    public C4667MYp A02;
    public InterfaceC6715NSj A03;
    public LDQ A04;
    public boolean A05;

    public static final void A00(C4024M8v c4024M8v) {
        String strA02 = c4024M8v.A0I().A02();
        if ("WriteWithAIFeedbackBottomSheet".equals(strA02)) {
            LDQ ldq = c4024M8v.A04;
            if (ldq == null) {
                csz.A0x("viewModel");
                throw 0S4.createAndThrow();
            }
            c4024M8v.A0N(C5341Mml.A00(null, null, MEJ.Default, null, ldq.A02(), null, c4024M8v.A02.A03, null, null, null, null, null, 1073731583, 0L, false, false, false, false, false, false, false));
            return;
        }
        if ("WriteWithAIBadReasonBottomSheet".equals(strA02)) {
            LDQ ldq2 = c4024M8v.A04;
            if (ldq2 == null) {
                csz.A0x("viewModel");
                throw 0S4.createAndThrow();
            }
            C4667MYp c4667MYp = c4024M8v.A02;
            c4024M8v.A0N(C5341Mml.A00(null, null, MEJ.Default, null, ldq2.A03(), null, c4667MYp.A03, null, null, null, null, null, 1073731583, 0L, false, false, false, false, false, false, false));
        }
    }
}
