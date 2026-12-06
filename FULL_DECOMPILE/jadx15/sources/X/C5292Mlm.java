package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.status.data.model.StatusAudioAssetStatus;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mlm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5292Mlm {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public StatusElementModel$StatusAudioElementModel A04;
    public StatusElementModel$StatusAudioElementModel A05;
    public 7tW A06;
    public PlayerOrigin A07;
    public 9Sz A08;
    public String A09;
    public 02y A0A;
    public 02y A0B;
    public 02y A0C;
    public Yoq A0D;
    public Yoq A0E;
    public Yoq A0F;
    public Yoq A0G;
    public Yoq A0H;
    public Yoq A0I;
    public Yoq A0J;
    public Fuk A0K;
    public Fuk A0L;
    public Fuk A0M;
    public Fuk A0N;
    public Fuk A0O;
    public Fuk A0P;
    public Fuk A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;

    public static final 02y A00(StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel) {
        String str = statusElementModel$StatusAudioElementModel.A03;
        if (str == null) {
            C5066MgM c5066MgM = C5066MgM.A00;
            String str2 = statusElementModel$StatusAudioElementModel.A02;
            synchronized (c5066MgM) {
                csz.A0n(str2);
                str = (String) C5066MgM.A01.get(str2);
            }
        }
        if (str == null || QJX.A19(statusElementModel$StatusAudioElementModel.A02) || statusElementModel$StatusAudioElementModel.A00 == StatusAudioAssetStatus.FAILED) {
            return null;
        }
        return 02y.A00(str, 8vZ.A03);
    }

    public static final void A01(C5292Mlm c5292Mlm) {
        C5292Mlm c5292Mlm2;
        if (c5292Mlm.A0C != null) {
            WeakReference weakReference = MJQ.A00;
            if (weakReference != null && (c5292Mlm2 = (C5292Mlm) weakReference.get()) != null && c5292Mlm2 != c5292Mlm) {
                c5292Mlm2.A0X = false;
                if (c5292Mlm2.A0J.getValue() == EnumC4095MBp.LOADING || c5292Mlm2.A0W || c5292Mlm2.A0V) {
                    c5292Mlm2.A06();
                }
            }
            MJQ.A00 = 18k.A10(c5292Mlm);
            c5292Mlm.A0Y = true;
            Dhh.A1I(c5292Mlm.A0J, EnumC4095MBp.LOADING);
        }
    }

    public static final void A02(C5292Mlm c5292Mlm) {
        Dhg.A1K(c5292Mlm.A0H, Dhh.A0f(c5292Mlm.A0J, EnumC4095MBp.STOPPED), ANR.A0i());
        c5292Mlm.A01 = 0;
        StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = c5292Mlm.A05;
        if (statusElementModel$StatusAudioElementModel != null) {
            A03(c5292Mlm, statusElementModel$StatusAudioElementModel);
        }
    }

    public static final void A03(C5292Mlm c5292Mlm, StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel) {
        c5292Mlm.A04 = statusElementModel$StatusAudioElementModel;
        c5292Mlm.A05 = null;
        c5292Mlm.A0A = c5292Mlm.A0U ? null : A00(statusElementModel$StatusAudioElementModel);
        String str = statusElementModel$StatusAudioElementModel.A04;
        02y r2 = null;
        if (str != null && !QJX.A19(statusElementModel$StatusAudioElementModel.A02) && statusElementModel$StatusAudioElementModel.A00 == StatusAudioAssetStatus.READY) {
            r2 = 02y.A00(str, 8vZ.A05);
        }
        c5292Mlm.A0B = r2;
        02y r0 = c5292Mlm.A0A;
        if (r0 != null) {
            r2 = r0;
        }
        c5292Mlm.A0C = r2;
        Dhg.A1K(c5292Mlm.A0D, Dhh.A0f(c5292Mlm.A0F, Boolean.valueOf(001.A1T(r2))), statusElementModel$StatusAudioElementModel);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d A[PHI: r1
      0x003d: PHI (r1v8 int) = (r1v1 int), (r1v9 int) binds: [B:25:0x0070, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void A04() {
        int iA01;
        int i;
        float f;
        String str = this.A09;
        PlayerOrigin playerOrigin = this.A07;
        csz.A0n(str);
        csz.A0o(playerOrigin);
        Aju ajuA03 = ((AaG) 195.A02(65942)).A0B(playerOrigin, str).A03();
        if (ajuA03 != null) {
            int iBRt = ajuA03.BRt();
            Aju ajuA04 = ((AaG) 195.A02(65942)).A0B(playerOrigin, str).A03();
            if ((ajuA04 == null || (iA01 = ajuA04.DST()) <= 0) && (iA01 = (int) (HqB.A01(this.A04.A05.size()) / 2)) <= 0) {
                i = iBRt;
            } else {
                i = 0;
                if (iBRt >= 0) {
                    i = iA01;
                    if (iBRt <= iA01) {
                        i = iBRt;
                    }
                }
            }
            this.A01 = i;
            Yoq yoq = this.A0H;
            if (iA01 > 0) {
                int i2 = (iBRt * 100) / iA01;
                if (i2 < 0) {
                    i2 = 0;
                } else if (i2 > 100) {
                    i2 = 100;
                }
                f = i2 / 100.0f;
            } else {
                f = 0.0f;
            }
            Dhh.A1I(yoq, Float.valueOf(f));
        }
    }

    public final void A05() {
        Yoq yoq = this.A0J;
        if ((yoq.getValue() == EnumC4095MBp.PAUSED || yoq.getValue() == EnumC4095MBp.STOPPED) && this.A0Y) {
            this.A0Y = false;
            NotesMusicGrootComponent.Companion.A03(this.A07, this.A09);
        }
        if (this.A0W && yoq.getValue() == EnumC4095MBp.STOPPED) {
            this.A0W = false;
            A01(this);
        }
    }

    public final void A06() {
        this.A0X = false;
        this.A0W = false;
        this.A0V = false;
        Dhi.A1G(false, this.A0E);
        A02(this);
        A05();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    public final void A07(StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel) {
        Object value;
        Object objA0o;
        Yoq yoq = AbstractC4592MVr.A00;
        String str = statusElementModel$StatusAudioElementModel.A02;
        StatusAudioAssetStatus statusAudioAssetStatus = statusElementModel$StatusAudioElementModel.A00;
        boolean zA1S = 18m.A1S(str, statusAudioAssetStatus);
        if (statusAudioAssetStatus != StatusAudioAssetStatus.UNKNOWN) {
            Yoq yoq2 = AbstractC4592MVr.A00;
            do {
                value = yoq2.getValue();
                objA0o = Dhh.A0o(str, statusAudioAssetStatus, 4NS.A0H(str, (java.util.Map) value));
                if (objA0o.size() > 64) {
                    List listA1R = QJb.A1R(objA0o.entrySet(), objA0o.size() - 64);
                    objA0o = Dhg.A0m(Dhq.A0M(listA1R));
                    Iterator it = listA1R.iterator();
                    while (it.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(it);
                        02y r0 = 02y.A00(entryA1A.getKey(), entryA1A.getValue());
                        objA0o.put(r0.first, r0.second);
                    }
                }
            } while (!yoq2.AYl(value, objA0o));
        }
        A08(statusElementModel$StatusAudioElementModel);
        if (this.A0V) {
            Yoq yoq3 = this.A0J;
            if (yoq3.getValue() == EnumC4095MBp.STOPPED) {
                this.A0V = false;
                Object objA0f = Dhh.A0f(this.A0E, false);
                if (!this.A0T) {
                    A01(this);
                } else {
                    this.A0X = zA1S;
                    Dhg.A1K(yoq3, objA0f, EnumC4095MBp.PAUSED);
                }
            }
        }
    }

    public final void A08(StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel) {
        csz.A0q(statusElementModel$StatusAudioElementModel, 0);
        StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel2 = this.A05;
        if (statusElementModel$StatusAudioElementModel2 == null) {
            statusElementModel$StatusAudioElementModel2 = this.A04;
        }
        if (statusElementModel$StatusAudioElementModel2.A00 == StatusAudioAssetStatus.READY) {
            StatusAudioAssetStatus statusAudioAssetStatus = statusElementModel$StatusAudioElementModel.A00;
            MS1 ms1 = MS1.$redex_init_class;
            int iOrdinal = statusAudioAssetStatus.ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
            } else if (statusElementModel$StatusAudioElementModel.A04 == null && statusElementModel$StatusAudioElementModel2.A04 != null) {
                return;
            }
        }
        EnumC4095MBp enumC4095MBp = (EnumC4095MBp) this.A0J.getValue();
        MS1 ms2 = MS1.$redex_init_class;
        int iOrdinal2 = enumC4095MBp.ordinal();
        if (iOrdinal2 == 0 || iOrdinal2 == 3) {
            if (statusElementModel$StatusAudioElementModel.equals(this.A04)) {
                return;
            }
            A03(this, statusElementModel$StatusAudioElementModel);
        } else {
            if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                throw 18k.A1A();
            }
            if (statusElementModel$StatusAudioElementModel.equals(this.A04)) {
                statusElementModel$StatusAudioElementModel = null;
            }
            this.A05 = statusElementModel$StatusAudioElementModel;
        }
    }
}
