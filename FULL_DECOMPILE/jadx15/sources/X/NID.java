package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.Note;
import com.meta.metaai.promptsheet.creation.impl.data.ThreadPromptSheetAIRepository;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NID extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NID(M6U m6u, 5Bx r3) {
        super(2, r3);
        this.$t = 10;
        this.A05 = m6u;
    }

    public final 5Bx create(Object obj, 5Bx r14) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int i;
        NID nid;
        NID nid2;
        NID nid3;
        Object obj7;
        Object obj8;
        int i2;
        Object obj9;
        Object obj10;
        int i3;
        switch (this.$t) {
            case 0:
                nid2 = new NID(this.A01, this.A02, this.A03, this.A05, r14, 0);
                nid2.A04 = obj;
                return nid2;
            case TonePalette.NEUTRAL /* 1 */:
                Object obj11 = this.A05;
                return new NID(this.A01, this.A02, this.A03, obj11, r14, 1);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                5Oq r3 = (5Oq) this.A04;
                return new NID((RGy) this.A03, (RXB) this.A01, (WeakReference) this.A02, r14, r3);
            case 3:
                obj7 = this.A05;
                obj8 = this.A01;
                i2 = 3;
                nid3 = new NID(obj8, obj7, r14, i2);
                nid3.A02 = obj;
                return nid3;
            case 4:
                obj7 = this.A05;
                obj8 = this.A01;
                i2 = 4;
                nid3 = new NID(obj8, obj7, r14, i2);
                nid3.A02 = obj;
                return nid3;
            case 5:
                C5843MwR c5843MwR = (C5843MwR) this.A05;
                nid = new NID((Context) this.A01, (Note) this.A02, c5843MwR, r14);
                nid.A03 = obj;
                return nid;
            case 6:
                nid3 = new NID(this.A01, this.A05, r14, 6);
                nid3.A02 = obj;
                return nid3;
            case 7:
                obj4 = this.A02;
                obj2 = this.A05;
                obj6 = this.A01;
                obj5 = this.A03;
                obj3 = this.A04;
                i = 7;
                return new NID(obj6, obj3, obj2, obj5, obj4, r14, i);
            case 8:
                obj9 = this.A05;
                obj10 = this.A01;
                i3 = 8;
                return new NID(obj10, obj9, r14, i3);
            case 9:
                obj5 = this.A03;
                obj4 = this.A02;
                obj2 = this.A05;
                obj6 = this.A01;
                obj3 = this.A04;
                i = 9;
                return new NID(obj6, obj3, obj2, obj5, obj4, r14, i);
            case 10:
                return new NID((M6U) this.A05, r14);
            case 11:
                nid2 = new NID((ThreadPromptSheetAIRepository) this.A02, (M9B) this.A01, r14, (Fuj) this.A03);
                nid2.A04 = obj;
                return nid2;
            case 12:
                obj3 = this.A04;
                obj2 = this.A05;
                obj6 = this.A01;
                obj5 = this.A03;
                obj4 = this.A02;
                i = 12;
                return new NID(obj6, obj3, obj2, obj5, obj4, r14, i);
            case 13:
                nid = new NID((5tF) this.A02, (5Mf) this.A01, r14);
                nid.A03 = obj;
                return nid;
            case 14:
                obj2 = this.A05;
                obj3 = this.A04;
                obj4 = this.A02;
                obj5 = this.A03;
                obj6 = this.A01;
                i = 14;
                return new NID(obj6, obj3, obj2, obj5, obj4, r14, i);
            default:
                obj9 = this.A05;
                obj10 = this.A01;
                i3 = 15;
                return new NID(obj10, obj9, r14, i3);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NID nid;
        if (10 - this.$t != 0) {
            nid = (NID) 18k.A1C(obj2, obj, this);
        } else {
            nid = new NID((M6U) this.A05, (5Bx) obj2);
        }
        return nid.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:230:0x057f  */
    /* JADX WARN: Code duplicated, block: B:255:0x064e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:308:0x082f A[Catch: Exception -> 0x0878, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0878, blocks: (B:272:0x0760, B:273:0x0763, B:275:0x0769, B:277:0x0771, B:279:0x0777, B:281:0x0780, B:282:0x0783, B:284:0x0789, B:286:0x0795, B:288:0x079b, B:290:0x07a1, B:292:0x07a7, B:294:0x07c6, B:295:0x07cf, B:297:0x07d5, B:299:0x07dd, B:301:0x07e3, B:303:0x0816, B:306:0x081e, B:316:0x086b, B:317:0x0870, B:308:0x082f, B:310:0x0842, B:311:0x0848, B:313:0x084c, B:315:0x0865, B:318:0x0873, B:319:0x0877, B:269:0x0692), top: B:358:0x065f }] */
    /* JADX WARN: Code duplicated, block: B:60:0x018f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:211:0x0518 -> B:193:0x04ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v36 java.lang.Object, still in use, count: 2, list:
          (r2v36 java.lang.Object) from 0x04c8: PHI (r2 I:??) = (r2v30 java.lang.Object), (r2v36 java.lang.Object) binds: [B:208:0x04f4, B:374:0x04c8] A[DONT_GENERATE, DONT_INLINE]
          (r2v36 java.lang.Object) from 0x04c0: CHECK_CAST (X.b8p) (r2v36 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 2296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NID.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NID(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, 5Bx r7, int i) {
        super(2, r7);
        this.$t = i;
        this.A03 = obj4;
        this.A02 = obj5;
        this.A05 = obj3;
        this.A01 = obj;
        this.A04 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NID(ThreadPromptSheetAIRepository threadPromptSheetAIRepository, M9B m9b, 5Bx r4, Fuj fuj) {
        super(2, r4);
        this.$t = 11;
        this.A02 = threadPromptSheetAIRepository;
        this.A01 = m9b;
        this.A03 = fuj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NID(Object obj, Object obj2, Object obj3, Object obj4, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A03 = obj3;
        this.A05 = obj4;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NID(RGy rGy, RXB rxb, WeakReference weakReference, 5Bx r5, 5Oq r6) {
        super(2, r5);
        this.$t = 2;
        this.A04 = r6;
        this.A03 = rGy;
        this.A02 = weakReference;
        this.A01 = rxb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NID(Context context, Note note, C5843MwR c5843MwR, 5Bx r5) {
        super(2, r5);
        this.$t = 5;
        this.A05 = c5843MwR;
        this.A02 = note;
        this.A01 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NID(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A05 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NID(5tF r2, 5Mf r3, 5Bx r4) {
        super(2, r4);
        this.$t = 13;
        this.A02 = r2;
        this.A01 = r3;
    }
}
