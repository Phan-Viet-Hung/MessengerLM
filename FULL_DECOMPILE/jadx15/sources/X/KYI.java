package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYI implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KYI(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.$t = i;
        this.A03 = obj3;
        this.A01 = obj2;
        this.A04 = str;
        this.A00 = obj;
        this.A02 = obj4;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                csz.A0n(th);
                ((JU6) this.A03).A01.remove(this.A04);
                0sS.A0I("MsgrStoryPreviewOwnerCheck", "Story Preview owner lookup failed", th);
                Function0 function0 = (Function0) this.A00;
                Function0 function1 = (Function0) this.A02;
                try {
                    if (18m.A1b(function0)) {
                        function1.invoke();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    0sS.A0N("MsgrStoryPreviewOwnerCheck", e, "Story Preview long-press callback failed");
                    return;
                }
            case TonePalette.NEUTRAL /* 1 */:
                0sS.A0F("ThreadCutoverViewOpenHelper", "failed to resolve one to one thread key");
                return;
            default:
                csz.A0q(th, 0);
                Iot iot = (Iot) this.A02;
                synchronized (iot) {
                    iot.A03 = false;
                }
                7Br.A1W("Failed to fetch next page for collection ", this.A04, th, "MetaMediaCloudRepository");
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[LOOP:1: B:20:0x005c->B:22:0x0062, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Code duplicated, block: B:87:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0119 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v7 java.lang.Object, still in use, count: 2, list:
          (r5v7 java.lang.Object) from 0x004e: PHI (r5 I:??) = (r5v3 java.lang.Object), (r5v7 java.lang.Object) binds: [B:23:0x006e, B:82:0x004e] A[DONT_GENERATE, DONT_INLINE]
          (r5v7 java.lang.Object) from 0x0044: CHECK_CAST (X.IpK) (r5v7 java.lang.Object)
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
    public /* bridge */ /* synthetic */ void onSuccess(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.KYI.onSuccess(java.lang.Object):void");
    }
}
