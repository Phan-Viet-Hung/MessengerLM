package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEG extends 9S6 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public LEG(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0130  */
    public void A05(RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Function1 function1;
        Vxs vxs;
        View viewA07;
        int iA04;
        List list;
        Vxs vxs2;
        View viewA08;
        LinearLayoutManager linearLayoutManager2;
        int iA24;
        Object objValueOf;
        LinearLayoutManager linearLayoutManager3;
        switch (this.$t) {
            case 0:
                boolean z = false;
                csz.A0q(recyclerView, 0);
                if (i != 0) {
                    z = true;
                    if (i != 1) {
                    }
                } else {
                    LinearLayoutManager linearLayoutManager4 = recyclerView.A0J;
                    if ((linearLayoutManager4 instanceof LinearLayoutManager) && (linearLayoutManager2 = linearLayoutManager4) != null && (iA24 = linearLayoutManager2.A24()) != -1) {
                        View viewA1j = linearLayoutManager2.A1j(iA24);
                        2np r1 = (2np) this.A01;
                        Integer numValueOf = Integer.valueOf(iA24);
                        csz.A0q(r1, 0);
                        r1.A03(numValueOf);
                        2np r2 = (2np) this.A02;
                        Integer numValueOf2 = Integer.valueOf(viewA1j != null ? viewA1j.getTop() : 0);
                        csz.A0q(r2, 0);
                        r2.A03(numValueOf2);
                    }
                }
                2np r3 = (2np) this.A00;
                Boolean boolValueOf = Boolean.valueOf(z);
                csz.A0n(r3);
                r3.A03(boolValueOf);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(recyclerView);
                if (i == 0) {
                    LinearLayoutManager linearLayoutManager5 = recyclerView.A0J;
                    if ((linearLayoutManager5 instanceof LinearLayoutManager) && (linearLayoutManager = linearLayoutManager5) != null) {
                        2Vu r4 = (2Vu) this.A00;
                        REL rel = (REL) this.A01;
                        QqK qqK = (QqK) this.A02;
                        int iA23 = linearLayoutManager.A23();
                        if (iA23 != -1) {
                            if (iA23 != Fv7.A04(r4)) {
                                L88.A00(r4, iA23, 8);
                                if (rel == null) {
                                    qqK.A09.A09(iA23);
                                }
                                break;
                            } else if (rel == null) {
                            }
                            function1 = rel.A04;
                            if (function1 != null) {
                                objValueOf = Integer.valueOf(iA23);
                                function1.invoke(objValueOf);
                            }
                        }
                        break;
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (i == 0) {
                    Function0 function0 = (Function0) this.A02;
                    function0.invoke();
                } else if (i == 1) {
                    2np r5 = (2np) this.A00;
                    if (!Fv7.A1a(r5)) {
                        4HW.A1R(this.A01);
                        r5.A01();
                    }
                }
                break;
            case 3:
                csz.A0n(recyclerView);
                C3021LmL c3021LmL = (C3021LmL) this.A02;
                Function0 function2 = c3021LmL.A03;
                if (function2 != null) {
                    function2.invoke();
                }
                3Cz r0 = ((62i) this.A01).A00;
                if (r0 != null && (vxs2 = r0.A00) != null && (viewA08 = vxs2.A07(recyclerView.A0J)) != null && recyclerView.A0J != null && (iA04 = 6C7.A04(viewA08)) >= 0) {
                    list = c3021LmL.A02;
                    if (iA04 < list.size()) {
                        Fv3.A1R((2Vu) this.A00, iA04);
                    }
                    break;
                }
                break;
            case 4:
                csz.A0n(recyclerView);
                if (i == 0) {
                    ((C3171Lol) this.A02).A03.invoke(C6093N1r.A00);
                }
                3Cz r6 = ((62i) this.A01).A00;
                if (r6 != null && (vxs = r6.A00) != null && (viewA07 = vxs.A07(recyclerView.A0J)) != null && recyclerView.A0J != null && (iA04 = 6C7.A04(viewA07)) >= 0) {
                    list = ((C3171Lol) this.A02).A02;
                    if (iA04 < list.size()) {
                        Fv3.A1R((2Vu) this.A00, iA04);
                    }
                    break;
                }
                break;
            default:
                csz.A0n(recyclerView);
                if (i != 0) {
                    if (i != 1 || (function0 = ((C3129Lo5) this.A02).A05) == null) {
                    }
                    function0.invoke();
                    break;
                } else if (AbstractC1602L6v.A1Z(this.A00)) {
                    LinearLayoutManager linearLayoutManager6 = recyclerView.A0J;
                    if ((linearLayoutManager6 instanceof LinearLayoutManager) && (linearLayoutManager3 = linearLayoutManager6) != null) {
                        C3129Lo5 c3129Lo5 = (C3129Lo5) this.A02;
                        LER ler = (LER) this.A01;
                        int iA25 = linearLayoutManager3.A23();
                        if (iA25 != -1 && iA25 != c3129Lo5.A00 && (function1 = c3129Lo5.A07) != null) {
                            int i2 = ler.A00;
                            int i3 = ler.A01;
                            MOY moy = new MOY();
                            moy.A00 = iA25;
                            moy.A01 = i2;
                            moy.A02 = i3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            objValueOf = moy;
                            function1.invoke(objValueOf);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
