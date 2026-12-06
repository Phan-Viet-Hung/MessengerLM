package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY9 implements 655 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ K5y A01;
    public final /* synthetic */ Boolean A02;
    public final /* synthetic */ Long A03;
    public final /* synthetic */ boolean A04;

    public KY9(K5y k5y, Boolean bool, Long l, int i, boolean z) {
        this.A01 = k5y;
        this.A02 = bool;
        this.A03 = l;
        this.A00 = i;
        this.A04 = z;
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r1 == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        r8 = r15.A00;
        r3 = r15.A04;
        r13 = r2.A04;
        r0 = X.AOH.A00(r2.A09());
        r1 = X.68W.A05();
        r6 = X.7FG.A02(r0);
        r0 = X.18k.A0a(r6, 0);
        r5 = X.390.A06(r0);
        r7 = X.390.A01(r5, "runTamClientAttachmentGetCountInRange");
        X.18k.A1T(X.18m.A1L(r5, r0, new X.KT2(r5, r6, r7, r8, r2.A0I.A01, r11, r13 - 1)), r7);
        X.Hqd.A02(r5, r1, 74);
        X.K5y.A06(r2, new X.KY3(1, r2, r3), r1);
        r2.A04 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0087, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008a, code lost:
    
        if (r8.A01 != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ void onSuccess(java.lang.Object r16) {
        /*
            r15 = this;
            r8 = r16
            X.Ino r8 = (X.Ino) r8
            r4 = 0
            X.csz.A0q(r8, r4)
            long r11 = r8.A00
            X.K5y r2 = r15.A01
            long r5 = r2.A04
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 >= 0) goto L87
            java.lang.Boolean r7 = r15.A02
            if (r7 == 0) goto L88
            java.lang.Long r5 = r15.A03
            if (r5 == 0) goto L88
            X.5k2 r3 = X.1B2.A09()
            r0 = 36318647181915785(0x81079e00003689, double:3.031396949072872E-306)
            boolean r0 = X.18k.A1Y(r3, r0)
            if (r0 == 0) goto L88
            boolean r0 = r8.A01
            if (r0 == 0) goto L8d
            long r5 = r5.longValue()
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            r1 = 0
            if (r0 >= 0) goto L37
            r1 = 1
        L37:
            boolean r0 = r7.booleanValue()
            if (r0 == 0) goto L8d
            if (r1 != 0) goto L8d
        L3f:
            int r8 = r15.A00
            boolean r3 = r15.A04
            long r13 = r2.A04
            X.AOH r5 = r2.A09()
            com.facebook.messaging.model.threadkey.ThreadKey r0 = r2.A0I
            long r9 = r0.A01
            r0 = 1
            long r13 = r13 - r0
            X.7FG r0 = X.AOH.A00(r5)
            com.google.common.util.concurrent.SettableFuture r1 = X.68W.A05()
            X.26A r6 = X.7FG.A02(r0)
            X.5He r0 = X.18k.A0a(r6, r4)
            X.37V r5 = X.390.A06(r0)
            java.lang.String r4 = "runTamClientAttachmentGetCountInRange"
            int r7 = X.390.A01(r5, r4)
            X.KT2 r4 = new X.KT2
            r4.<init>(r5, r6, r7, r8, r9, r11, r13)
            boolean r0 = X.18m.A1L(r5, r0, r4)
            X.18k.A1T(r0, r7)
            r0 = 74
            X.Hqd.A02(r5, r1, r0)
            r4 = 1
            X.KY3 r0 = new X.KY3
            r0.<init>(r4, r2, r3)
            X.K5y.A06(r2, r0, r1)
            r2.A04 = r11
        L87:
            return
        L88:
            boolean r0 = r8.A01
            if (r0 == 0) goto L8d
            goto L3f
        L8d:
            r2.A0A()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.KY9.onSuccess(java.lang.Object):void");
    }
}
