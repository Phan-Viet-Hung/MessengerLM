package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOQ extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOQ(EnumC4097MBr enumC4097MBr, String str) {
        super(1);
        this.$t = 2;
        this.A03 = str;
        this.A01 = enumC4097MBr;
        this.A02 = null;
        this.A00 = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v4 java.lang.Object, still in use, count: 2, list:
          (r4v4 java.lang.Object) from 0x002d: PHI (r4 I:??) = (r4v1 java.lang.Object), (r4v4 java.lang.Object) binds: [B:20:0x005b, B:28:0x002d] A[DONT_GENERATE, DONT_INLINE]
          (r4v4 java.lang.Object) from 0x0021: CHECK_CAST (com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction) (r4v4 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.$t
            switch(r0) {
                case 0: goto L7;
                case 1: goto L5d;
                case 2: goto L81;
                case 3: goto L9d;
                default: goto L5;
            }
        L5:
            r0 = 0
            return r0
        L7:
            com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive r9 = (com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive) r9
            X.csz.A0n(r9)
            java.util.List r0 = r9.A0A
            java.lang.Object r3 = r8.A00
            com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction r3 = (com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction) r3
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r4 = r2.next()
            r0 = r4
            com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction r0 = (com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction) r0
            java.lang.String r1 = r0.A00
            java.lang.String r0 = r3.A00
            boolean r0 = X.csz.areEqual(r1, r0)
            if (r0 == 0) goto L16
        L2d:
            com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction r4 = (com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction) r4
            if (r4 == 0) goto L58
            java.lang.Object r1 = r8.A01
            com.facebook.messaging.quicksnap.consumption.archive.cardviewer.MsgrQuicksnapArchiveCardLazyListFragment r1 = (com.facebook.messaging.quicksnap.consumption.archive.cardviewer.MsgrQuicksnapArchiveCardLazyListFragment) r1
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L58
            boolean r0 = X.AbstractC1601L6u.A1Y(r1)
            if (r0 != 0) goto L58
            X.Gq9 r0 = com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment.A00
            X.0YG r2 = X.18l.A0E(r1)
            java.lang.String r5 = r8.A03
            java.lang.String r6 = r8.A02
            X.7Hn r3 = com.facebook.messaging.quicksnap.consumption.archive.cardviewer.MsgrQuicksnapArchiveCardLazyListFragment.A03(r1)
            X.QS6 r0 = com.facebook.messaging.quicksnap.consumption.archive.cardviewer.MsgrQuicksnapArchiveCardLazyListFragment.A05(r1)
            java.lang.String r7 = r0.A0D
            com.facebook.messaging.quicksnap.consumption.archive.reactiondetail.MsgrQuicksnapReactionDetailBottomSheetFragment.A08(r2, r3, r4, r5, r6, r7)
        L58:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5b:
            r4 = 0
            goto L2d
        L5d:
            X.EsQ r9 = (X.EsQ) r9
            X.csz.A0n(r9)
            java.lang.Object r2 = r8.A00
            X.EzY r2 = (X.EzY) r2
            java.lang.String r4 = r8.A02
            java.lang.Object r3 = r8.A01
            X.FtZ r3 = (X.FtZ) r3
            java.lang.String r5 = r8.A03
            r6 = 5
            X.Fme r1 = new X.Fme
            r1.<init>(r2, r3, r4, r5, r6)
            r0 = -291232468(0xffffffffeea4252c, float:-2.540024E28)
            X.YLl r0 = X.XYn.A01(r1, r0)
            r9.A01(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L81:
            X.MmH r9 = (X.C5314MmH) r9
            X.csz.A0n(r9)
            java.lang.String r0 = r8.A03
            r9.A03 = r0
            java.lang.Object r0 = r8.A01
            X.MBr r0 = (X.EnumC4097MBr) r0
            r9.A00 = r0
            java.lang.String r0 = r8.A02
            r9.A02 = r0
            java.lang.Object r0 = r8.A00
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r9.A06 = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9d:
            X.MmH r9 = (X.C5314MmH) r9
            X.csz.A0n(r9)
            java.lang.String r0 = r8.A03
            r9.A03 = r0
            java.lang.Object r0 = r8.A01
            X.MBr r0 = (X.EnumC4097MBr) r0
            r9.A00 = r0
            java.lang.String r0 = r8.A02
            r9.A02 = r0
            java.lang.Object r0 = r8.A00
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r9.A06 = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NOQ.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOQ(Object obj, Object obj2, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = obj2;
    }
}
