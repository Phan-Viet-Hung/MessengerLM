package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.style.ImageSpan;
import com.facebook.common.callercontext.ContextChain;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mvm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5802Mvm implements VjB {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ LG3 A03;
    public final /* synthetic */ String A04;

    public C5802Mvm(LG3 lg3, String str, int i, int i2, int i3) {
        this.A03 = lg3;
        this.A02 = i;
        this.A00 = i2;
        this.A01 = i3;
        this.A04 = str;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void FNd(VFp vFp) {
        csz.A0n(vFp);
        LG3 lg3 = this.A03;
        Drawable drawableA00 = vFp.A00();
        csz.A0a(drawableA00);
        Rect rectA0L = 18k.A0L(drawableA00);
        rectA0L.right = rectA0L.left + this.A02;
        rectA0L.bottom = rectA0L.top + this.A00;
        drawableA00.setBounds(rectA0L);
        ImageSpan imageSpan = new ImageSpan(drawableA00, 1);
        int i = this.A01;
        lg3.insert(i, (CharSequence) "\u200c ");
        int i2 = i + 1;
        lg3.setSpan(imageSpan, i, i2, 33);
        String str = this.A04;
        if (str != null) {
            C1700LAq c1700LAq = new C1700LAq();
            c1700LAq.A00 = str;
            lg3.setSpan(c1700LAq, i, i2, 33);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void FNw(VFo vFo) {
        LG3 lg3 = this.A03;
        String str = this.A04;
        int i = this.A01;
        int i2 = i + 1;
        if (str != null) {
            C1700LAq c1700LAq = new C1700LAq();
            c1700LAq.A00 = str;
            lg3.setSpan(c1700LAq, i, i2, 33);
        }
        9Ae r3 = lg3.A02;
        int i3 = this.A02;
        int i4 = this.A00;
        Tx5 tx5 = (Tx5) vFo;
        String str2 = tx5.A06;
        if (str2 != null) {
            C5071MgT c5071MgT = (C5071MgT) tx5.A01.get();
            UNq.A00(r3);
            Uri uriA04 = 09E.A04(str2);
            MN6 mn6 = new MN6();
            mn6.A01 = i;
            mn6.A00 = 0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c5071MgT.A00(uriA04, Tx5.A00((ContextChain) null, tx5), mn6, Tx5.A01(tx5.A03, r3), lg3, i3, i4);
        }
    }
}
