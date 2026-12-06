package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.xapp.messaging.composer.emoji.event.EmojiLoggingEvent;
import com.google.common.collect.RegularImmutableMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEL extends 9S6 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public LEL(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = obj4;
        this.A00 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    public void A05(RecyclerView recyclerView, int i) {
        6C7 r2;
        2np r0;
        switch (this.$t) {
            case 0:
                boolean z = true;
                if (i == 1) {
                    r0 = (2np) this.A02;
                } else if (i == 0) {
                    r0 = (2np) this.A02;
                    z = false;
                }
                AbstractC1601L6u.A1Q(r0, z);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0q(recyclerView, 0);
                if (i == 0) {
                    ((2np) this.A02).A02();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(recyclerView);
                GZh gZh = (GZh) this.A03;
                gZh.A05.A05(recyclerView, i);
                if (i != 0) {
                    if (i == 1) {
                        gZh.A0A.Amc(EmojiLoggingEvent.A00(Gs5.A04, Gs8.A02, RegularImmutableMap.A03));
                    }
                    break;
                } else {
                    RecyclerView recyclerViewA00 = ((62i) this.A00).A00();
                    if (recyclerViewA00 != null && (r2 = recyclerViewA00.A0J) != null) {
                        GZh.A03(r2, (2Vu) this.A02, (int[]) this.A01);
                        break;
                    }
                }
                break;
            default:
                csz.A0q(recyclerView, 0);
                if (AbstractC1602L6v.A1Z(this.A01)) {
                    LinearLayoutManager linearLayoutManager = recyclerView.A0J;
                    csz.A0t(linearLayoutManager, 7Bq.A00(21));
                    int iA24 = linearLayoutManager.A24();
                    C3175Lop c3175Lop = (C3175Lop) this.A03;
                    MYH myh = (MYH) QJb.A13(c3175Lop.A0D, iA24);
                    View childAt = recyclerView.getChildAt(0);
                    Yod yod = c3175Lop.A0E;
                    Iterator it = yod.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        if (((M4Q) it.next()).A03.equals(myh != null ? myh.A01 : null)) {
                            if (i2 > -1 && !AbstractC1602L6v.A1Z(this.A02)) {
                                L88.A00((2Vu) this.A00, i2, 21);
                                Object objA13 = QJb.A13(yod, i2);
                                if (objA13 != null) {
                                    c3175Lop.A0C.invoke(Integer.valueOf(i2), objA13);
                                }
                            }
                            if (i == 0) {
                                L82.A02((2Vu) this.A02, 105);
                            }
                            Dhg.A1N(Integer.valueOf(iA24), c3175Lop.A0B, childAt != null ? childAt.getTop() : 0);
                        } else {
                            i2++;
                        }
                        break;
                    }
                    if (i == 0) {
                        L82.A02((2Vu) this.A02, 105);
                    }
                    Dhg.A1N(Integer.valueOf(iA24), c3175Lop.A0B, childAt != null ? childAt.getTop() : 0);
                }
                break;
        }
    }

    public void A06(RecyclerView recyclerView, int i, int i2) {
        int iA04;
        switch (this.$t) {
            case 0:
                if (!Fv7.A1a((2np) this.A02) || Fv7.A1a((2np) this.A01) || i2 == 0) {
                    return;
                }
                ((WYf) this.A03).A0I.invoke(Integer.valueOf(i2), Fv4.A0k(this.A00));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(recyclerView);
                if (Fv7.A1a((2np) this.A02)) {
                    return;
                }
                2np r7 = (2np) this.A01;
                C4633MXh c4633MXh = (C4633MXh) Fv3.A0u(r7);
                if (c4633MXh != null) {
                    int i3 = c4633MXh.A00;
                    6C7 r10 = recyclerView.A0J;
                    if (r10 != null) {
                        int width = recyclerView.getWidth() / 2;
                        int iA0e = r10.A0e();
                        int i4 = Integer.MAX_VALUE;
                        View view = null;
                        for (int i5 = 0; i5 < iA0e; i5++) {
                            View viewA0o = r10.A0o(i5);
                            if (viewA0o == null) {
                                throw 001.A0P();
                            }
                            int iAbs = Math.abs((viewA0o.getLeft() + (viewA0o.getWidth() / 2)) - width);
                            if (iAbs < i4) {
                                view = viewA0o;
                                i4 = iAbs;
                            }
                        }
                        if (view == null || (iA04 = 6C7.A04(view)) == -1 || iA04 == i3) {
                            return;
                        }
                        C4633MXh.A00(r7, (2Vu) this.A00, 0Rv.A01, iA04);
                        return;
                    }
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(recyclerView);
                ((GZh) this.A03).A05.A06(recyclerView, i, i2);
                return;
            default:
                return;
        }
    }
}
