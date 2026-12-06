package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MmW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5326MmW {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public long A04;
    public long A05;
    public Integer A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final 0MK A0E = AbstractC1601L6u.A0O();
    public final LinkedHashMap A0G = 18k.A13();
    public final Set A0H = 4HW.A18();
    public final Set A0F = 4HW.A18();

    public static final QuickPerformanceLogger A00(C5326MmW c5326MmW) {
        return AbstractC1602L6v.A0n(c5326MmW.A0E);
    }

    private final void A01() {
        long j = this.A05;
        if (this.A04 + j != 0) {
            A0F("media_network_count", j);
            A0F("media_cache_count", this.A04);
        }
    }

    private final void A02() {
        this.A0C = false;
        this.A06 = null;
        this.A03 = false;
        this.A0D = false;
        this.A0G.clear();
    }

    public static final void A03(C5326MmW c5326MmW, Long l) {
        c5326MmW.A01 = false;
        c5326MmW.A02 = true;
        c5326MmW.A0B = false;
        c5326MmW.A0A = false;
        c5326MmW.A00 = false;
        c5326MmW.A0F.clear();
        c5326MmW.A09 = false;
        c5326MmW.A08 = false;
        c5326MmW.A07 = false;
        c5326MmW.A05 = 0L;
        c5326MmW.A04 = 0L;
        c5326MmW.A0H.clear();
        0MK r0 = c5326MmW.A0E;
        if (l == null) {
            AbstractC1602L6v.A0n(r0).markerStart(971374594);
        } else {
            AbstractC1602L6v.A0n(r0).markerStart(971374594, 0, l.longValue(), TimeUnit.MILLISECONDS);
        }
        if (c5326MmW.A0C) {
            c5326MmW.A08();
        }
        Integer num = c5326MmW.A06;
        if (num != null) {
            c5326MmW.A0B(num);
        }
        if (c5326MmW.A03) {
            if (!c5326MmW.A02) {
                c5326MmW.A03 = true;
            } else if (!c5326MmW.A00) {
                c5326MmW.A00 = true;
                c5326MmW.A0C("music_playback_started");
            }
        }
        if (c5326MmW.A0D) {
            c5326MmW.A09();
        }
        LinkedHashMap linkedHashMap = c5326MmW.A0G;
        List<C4323MKu> listA1O = QJb.A1O(7Bs.A0z(linkedHashMap));
        linkedHashMap.clear();
        if (!(listA1O instanceof Collection) || !listA1O.isEmpty()) {
            Iterator it = listA1O.iterator();
            while (it.hasNext()) {
                if (((C4323MKu) it.next()).A01 != null) {
                    c5326MmW.A0I("status_photo_ready_at_start", true);
                    break;
                }
            }
        }
        for (C4323MKu c4323MKu : listA1O) {
            Integer num2 = c4323MKu.A01;
            String str = c4323MKu.A02;
            int i = c4323MKu.A00;
            if (num2 == null) {
                c5326MmW.A0D(str, i);
            } else {
                c5326MmW.A0E(str, i, num2);
            }
        }
        c5326MmW.A02();
    }

    public static final void A04(C5326MmW c5326MmW, String str, long j) {
        AbstractC1602L6v.A0n(c5326MmW.A0E).markerPoint(971374594, str, j, TimeUnit.MILLISECONDS);
    }

    private final void A05(String str, int i) {
        if (this.A0H.add(str)) {
            if (i == 2) {
                this.A05++;
            } else if (i == 3 || i == 4 || i == 5 || i == 6) {
                this.A04++;
            }
        }
    }

    public final void A06() {
        if (this.A01) {
            return;
        }
        if (this.A0B) {
            A07();
            return;
        }
        this.A01 = true;
        this.A02 = false;
        A02();
        A01();
        AbstractC1602L6v.A0n(this.A0E).markerEnd(971374594, (short) 4);
    }

    public final void A07() {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        this.A02 = false;
        A02();
        A01();
        AbstractC1602L6v.A0n(this.A0E).markerEnd(971374594, (short) 2);
    }

    public final void A08() {
        if (!this.A02) {
            this.A0C = true;
        } else {
            if (this.A0B) {
                return;
            }
            this.A0B = true;
            A0C("status_content_fully_rendered");
        }
    }

    public final void A09() {
        if (this.A02) {
            if (this.A08 || this.A09) {
                return;
            }
            this.A08 = true;
            A0C("status_photo_blur_shown");
            return;
        }
        Collection collectionA0z = 7Bs.A0z(this.A0G);
        if (!collectionA0z.isEmpty()) {
            Iterator it = collectionA0z.iterator();
            while (it.hasNext()) {
                if (((C4323MKu) it.next()).A01 != null) {
                    return;
                }
            }
        }
        this.A0D = true;
    }

    public final void A0A(C2470Lce c2470Lce, String str) {
        A03(this, Long.valueOf(c2470Lce.A02));
        A04(this, "fetch_by_id_start", c2470Lce.A01);
        A04(this, "fetch_by_id_fail", c2470Lce.A00);
        A0H(str, "Fetching the tapped status by id did not open the viewer");
    }

    public final void A0B(Integer num) {
        if (!this.A02) {
            this.A06 = num;
        } else {
            if (this.A0A) {
                return;
            }
            this.A0A = true;
            A0G("profile_pic_renderer", 1 - num.intValue() != 0 ? "fresco" : "mds");
            A0C("profile_pic_rendered");
        }
    }

    public final void A0C(String str) {
        AbstractC1602L6v.A0n(this.A0E).markerPoint(971374594, str);
    }

    public final void A0D(String str, int i) {
        csz.A0n(str);
        if (this.A02) {
            A05(str, i);
            if (this.A07) {
                return;
            }
            this.A07 = true;
            A0G("status_gif_first_origin", MSD.A00(i));
            A0C("status_gif_first_rendered");
            return;
        }
        LinkedHashMap linkedHashMap = this.A0G;
        if (linkedHashMap.get(str) == null) {
            C4323MKu c4323MKu = new C4323MKu();
            c4323MKu.A02 = str;
            c4323MKu.A00 = i;
            c4323MKu.A01 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            linkedHashMap.put(str, c4323MKu);
        }
    }

    public final void A0E(String str, int i, Integer num) {
        String str2;
        csz.A0n(str);
        if (!this.A02) {
            LinkedHashMap linkedHashMap = this.A0G;
            if (linkedHashMap.get(str) == null) {
                C4323MKu c4323MKu = new C4323MKu();
                c4323MKu.A02 = str;
                c4323MKu.A00 = i;
                c4323MKu.A01 = num;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                linkedHashMap.put(str, c4323MKu);
                return;
            }
            return;
        }
        A05(str, i);
        if (this.A09) {
            return;
        }
        this.A09 = true;
        A0G("status_photo_first_origin", MSD.A00(i));
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                str2 = "full";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str2 = "unknown";
                break;
            default:
                str2 = "preview";
                break;
        }
        A0G("status_photo_first_source", str2);
        A0C("status_photo_first_rendered");
    }

    public final void A0F(String str, long j) {
        AbstractC1602L6v.A0n(this.A0E).markerAnnotate(971374594, str, j);
    }

    public final void A0G(String str, String str2) {
        csz.A0o(str2);
        AbstractC1602L6v.A0n(this.A0E).markerAnnotate(971374594, str, str2);
    }

    public final void A0H(String str, String str2) {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        this.A02 = false;
        A02();
        A0G("error_type", str);
        A0G("error_message", str2);
        A01();
        AbstractC1602L6v.A0n(this.A0E).markerEnd(971374594, (short) 3);
    }

    public final void A0I(String str, boolean z) {
        AbstractC1602L6v.A0n(this.A0E).markerAnnotate(971374594, str, z);
    }

    public boolean equals(Object obj) {
        return obj instanceof C5326MmW;
    }

    public int hashCode() {
        return C5326MmW.class.hashCode();
    }
}
