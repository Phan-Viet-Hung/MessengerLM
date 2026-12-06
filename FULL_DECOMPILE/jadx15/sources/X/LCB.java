package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.meta.metaai.aistudio.immersivethread.embodiment.render.AlphaMaskTextureViewRenderer;
import com.meta.metaai.aistudio.immersivethread.view.StackedMediaView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCB extends FrameLayout implements ifp {
    public C4705MaH A00;
    public C1713LBf A01;
    public C5148Mhn A02;
    public StackedMediaView A03;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void AQX(Function0 function0) {
        List<MNH> list;
        C5148Mhn c5148Mhn = this.A02;
        if (c5148Mhn == null || (list = c5148Mhn.A01) == null) {
            list = QJa.A00;
        }
        for (MNH mnh : list) {
            Context contextA08 = 18l.A08(this);
            Yuz yuz = new Yuz(contextA08, null, 0);
            yuz.A02 = C6567NMp.A08(111);
            AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = new AlphaMaskTextureViewRenderer(contextA08, (AttributeSet) null, 0);
            yuz.A01 = alphaMaskTextureViewRenderer;
            AbstractC1601L6u.A1K(yuz, alphaMaskTextureViewRenderer, -1);
            TextView textView = new TextView(contextA08);
            textView.setTextColor(-1);
            textView.setTextSize(2, 14.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setGravity(17);
            Resources resources = textView.getResources();
            textView.setPadding((int) (resources.getDisplayMetrics().density * 8.0f), (int) (resources.getDisplayMetrics().density * 4.0f), (int) (resources.getDisplayMetrics().density * 8.0f), (int) (4.0f * resources.getDisplayMetrics().density));
            yuz.A00 = textView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388659;
            Resources resources2 = yuz.getResources();
            layoutParams.setMargins((int) (resources2.getDisplayMetrics().density * 8.0f), (int) (8.0f * resources2.getDisplayMetrics().density), 0, 0);
            yuz.addView(textView, layoutParams);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer2 = yuz.A01;
            String str = mnh.A01;
            csz.A0q(str, 0);
            yuz.A00.setText(str);
            C5148Mhn c5148Mhn2 = this.A02;
            if (c5148Mhn2 != null) {
                yuz.A01.A02(c5148Mhn2.A04, c5148Mhn2.A06);
            }
            yuz.setVisibility(0);
            yuz.setAlpha(1.0f);
            yuz.A01.A00();
            yuz.A01.A01();
            C1618L7l c1618L7lA04 = C1618L7l.A04(this, 87);
            yuz.A02 = c1618L7lA04;
            yuz.A01.A00 = c1618L7lA04;
            C4705MaH c4705MaH = this.A00;
            if (c4705MaH != null) {
                c4705MaH.A01(alphaMaskTextureViewRenderer2, mnh.A00);
            }
            this.A01.A00(yuz, mnh.A00);
        }
    }

    public void AhA() {
        setKeepScreenOn(false);
        this.A01.removeAllViews();
    }

    public void FDp() {
    }

    public void FLx(Runnable runnable) {
        super.post(runnable);
    }

    public void G35(C5155Mhu c5155Mhu) {
    }
}
