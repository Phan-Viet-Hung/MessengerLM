package X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.patterns.multiselect.FDSMultiSelectPatternDataFetch;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2C extends 59f {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Bundle A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ViewerContext A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public CallerContext A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A09;

    public M2C() {
        super("FDSMultiSelectPatternProps");
        ((59f) this).A00 = -1;
    }

    public static int A02(M2C m2c) {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(m2c.A05), m2c.A04, Boolean.valueOf(m2c.A06), Boolean.valueOf(m2c.A07), Boolean.valueOf(m2c.A08), Integer.valueOf(m2c.A00), Integer.valueOf(m2c.A01), Boolean.valueOf(m2c.A09), m2c.A03});
    }

    public static M2C A03(Context context, Bundle bundle) {
        bundle.setClassLoader(context.getClassLoader());
        M2C m2c = new M2C();
        ((6BS) m2c).A00 = context.getApplicationContext();
        String[] strArr = {"allowSelectAll", "callerContext", "dataFetchProps", "isBottomSheet", "isCancelable", "isSkippable", "requestId", "selectionLimit", "showExplicitSkip", "viewerContext"};
        BitSet bitSetA0y = Fv3.A0y(10);
        bitSetA0y.clear();
        m2c.A05 = bundle.getBoolean("allowSelectAll");
        bitSetA0y.set(0);
        if (bundle.containsKey("callerContext")) {
            m2c.A04 = bundle.getParcelable("callerContext");
            bitSetA0y.set(1);
        }
        if (bundle.containsKey("dataFetchProps")) {
            m2c.A02 = bundle.getBundle("dataFetchProps");
            bitSetA0y.set(2);
        }
        m2c.A06 = bundle.getBoolean("isBottomSheet");
        bitSetA0y.set(3);
        m2c.A07 = bundle.getBoolean("isCancelable");
        bitSetA0y.set(4);
        m2c.A08 = bundle.getBoolean("isSkippable");
        bitSetA0y.set(5);
        m2c.A00 = bundle.getInt("requestId");
        bitSetA0y.set(6);
        m2c.A01 = bundle.getInt("selectionLimit");
        bitSetA0y.set(7);
        m2c.A09 = bundle.getBoolean("showExplicitSkip");
        bitSetA0y.set(8);
        if (bundle.containsKey("viewerContext")) {
            m2c.A03 = bundle.getParcelable("viewerContext");
            bitSetA0y.set(9);
        }
        3RF.A00(bitSetA0y, strArr, 10);
        return m2c;
    }

    public static boolean A04(Bundle bundle, Bundle bundle2) {
        if (bundle != null || bundle2 != null) {
            if (bundle != null && bundle2 != null && bundle.size() == bundle2.size()) {
                Set<String> setKeySet = bundle.keySet();
                if (setKeySet.containsAll(bundle2.keySet())) {
                    Iterator<String> it = setKeySet.iterator();
                    while (it.hasNext()) {
                        String strA0n = 001.A0n(it);
                        Object obj = bundle.get(strA0n);
                        Object obj2 = bundle2.get(strA0n);
                        if (!(obj instanceof Bundle) || !(obj2 instanceof Bundle) || A04((Bundle) obj, (Bundle) obj2)) {
                            if (obj == null) {
                                if (obj2 != null) {
                                    return false;
                                }
                            } else if (!obj.equals(obj2)) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public long A0C() {
        return Arrays.hashCode(new Object[0]);
    }

    public Bundle A0D() {
        Bundle bundleA06 = 001.A06();
        bundleA06.putBoolean("allowSelectAll", this.A05);
        CallerContext callerContext = this.A04;
        if (callerContext != null) {
            bundleA06.putParcelable("callerContext", callerContext);
        }
        Bundle bundle = this.A02;
        if (bundle != null) {
            bundleA06.putBundle("dataFetchProps", bundle);
        }
        bundleA06.putBoolean("isBottomSheet", this.A06);
        bundleA06.putBoolean("isCancelable", this.A07);
        bundleA06.putBoolean("isSkippable", this.A08);
        bundleA06.putInt("requestId", this.A00);
        bundleA06.putInt("selectionLimit", this.A01);
        bundleA06.putBoolean("showExplicitSkip", this.A09);
        ViewerContext viewerContext = this.A03;
        if (viewerContext != null) {
            bundleA06.putParcelable("viewerContext", viewerContext);
        }
        return bundleA06;
    }

    public 6x2 A0E(61a r2) {
        return FDSMultiSelectPatternDataFetch.create(r2, this);
    }

    public /* bridge */ /* synthetic */ 6BS A0F(Context context, Bundle bundle) {
        return A03(context, bundle);
    }

    public java.util.Map A0G(Context context) {
        new 5FR(context);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        HashMap mapA12 = 001.A12();
        001.A0W(AbstractC4586MVl.A01, this.A00);
        return mapA12;
    }

    public long A0I() {
        return A02(this);
    }

    public V7p A0J(5FR r2) {
        return M2B.create(r2, this);
    }

    public /* bridge */ /* synthetic */ 59f A0K(Context context, Bundle bundle) {
        return A03(context, bundle);
    }

    public boolean equals(Object obj) {
        CallerContext callerContext;
        CallerContext callerContext2;
        ViewerContext viewerContext;
        ViewerContext viewerContext2;
        if (this != obj) {
            if (obj instanceof M2C) {
                M2C m2c = (M2C) obj;
                if (this.A05 != m2c.A05 || (((callerContext = this.A04) != (callerContext2 = m2c.A04) && (callerContext == null || !callerContext.equals(callerContext2))) || !A04(this.A02, m2c.A02) || this.A06 != m2c.A06 || this.A07 != m2c.A07 || this.A08 != m2c.A08 || this.A00 != m2c.A00 || this.A01 != m2c.A01 || this.A09 != m2c.A09 || ((viewerContext = this.A03) != (viewerContext2 = m2c.A03) && (viewerContext == null || !viewerContext.equals(viewerContext2))))) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return A02(this);
    }

    public String toString() {
        StringBuilder sbA0q = 001.A0q();
        sbA0q.append(((6BS) this).A03);
        sbA0q.append(" allowSelectAll=");
        sbA0q.append(this.A05);
        CallerContext callerContext = this.A04;
        if (callerContext != null) {
            sbA0q.append(" callerContext=");
            001.A1K(sbA0q, callerContext);
        }
        Bundle bundle = this.A02;
        if (bundle != null) {
            sbA0q.append(" dataFetchProps=");
            001.A1K(sbA0q, bundle);
        }
        sbA0q.append(" isBottomSheet=");
        sbA0q.append(this.A06);
        sbA0q.append(" isCancelable=");
        sbA0q.append(this.A07);
        sbA0q.append(" isSkippable=");
        sbA0q.append(this.A08);
        sbA0q.append(" requestId=");
        sbA0q.append(this.A00);
        sbA0q.append(" selectionLimit=");
        sbA0q.append(this.A01);
        sbA0q.append(" showExplicitSkip=");
        sbA0q.append(this.A09);
        ViewerContext viewerContext = this.A03;
        if (viewerContext != null) {
            sbA0q.append(4HV.A00(61));
            001.A1K(sbA0q, viewerContext);
        }
        return sbA0q.toString();
    }
}
