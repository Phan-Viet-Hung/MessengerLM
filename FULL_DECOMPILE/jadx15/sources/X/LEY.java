package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEY extends RecyclerView {
    public final LE0 A00;
    public final 0MK A01;

    /* JADX WARN: Multi-variable type inference failed */
    public LEY() {
        super(0ZN.A00(), (AttributeSet) null);
        Context contextA08 = 18l.A08(this);
        LE0 le0 = new LE0();
        le0.A00 = contextA08;
        le0.A01 = new LinkedList();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = le0;
        this.A01 = 18v.A00(131396);
        A1A(le0);
        A1H(new LinearLayoutManager(contextA08));
        setBackgroundColor(Fv3.A01(contextA08, 1js.A1F));
        setMinimumHeight(100);
        1wa.A03(1Ef.A01(1EX.A06(false)), AbstractC1601L6u.A0g(NIB.A02(this, null, 0), ((XVK) this.A01.DRE()).A01));
        LEB leb = new LEB();
        leb.A01 = new Rect();
        TypedArray typedArrayObtainStyledAttributes = contextA08.obtainStyledAttributes(LEB.A03);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        leb.A02 = drawable;
        if (drawable == null) {
            android.util.Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        typedArrayObtainStyledAttributes.recycle();
        leb.A00 = 1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A1F(leb);
    }
}
