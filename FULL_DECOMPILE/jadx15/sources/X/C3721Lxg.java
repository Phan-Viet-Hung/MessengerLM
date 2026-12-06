package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3721Lxg extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Uri A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Message A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Ckh A05;

    public C3721Lxg() {
        super("MigXmaAudioPlaybackButton");
    }

    public void A0q(1PS r3, 1OT r4, 1Oh r5, 1Nv r6, int i, int i2) {
        csz.A0n(r3);
        csz.A0h(r6);
        int dimension = (int) r3.A04().getDimension(2132410379);
        34e.A06(r6, i, i2, dimension, dimension);
    }

    public void A0s(1PS r8, 1Oh r9, Object obj) {
        M2U m2u = (M2U) obj;
        FbUserSession fbUserSession = this.A03;
        Uri uri = this.A02;
        Ckh ckh = this.A05;
        int i = this.A01;
        int i2 = this.A00;
        Message message = this.A04;
        18n.A1B(r8, m2u, fbUserSession, uri);
        csz.A0h(ckh);
        M2U.A00(m2u, i);
        m2u.A00 = i2;
        Context context = r8.A0B;
        C4694Ma1 c4694Ma1 = new C4694Ma1(fbUserSession, m2u);
        HFd hFd = new HFd(23, fbUserSession, context, message);
        C4851Mci c4851Mci = (C4851Mci) 19I.A0F(c4694Ma1.A02);
        if (c4851Mci.A00 == null) {
            c4851Mci.A00 = (C5401Mnl) 195.A02(131414);
        }
        C4851Mci c4851Mci2 = (C4851Mci) 19I.A0F(c4694Ma1.A02);
        MKA mka = c4694Ma1.A00;
        C4614MWo c4614MWo = c4694Ma1.A04;
        if (mka != null) {
            c4851Mci2.A01.remove(mka.A01, c4614MWo);
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MKA mka2 = new MKA();
        mka2.A01 = uri;
        Uri uri2 = Uri.EMPTY;
        csz.A0b(uri2);
        mka2.A00 = uri2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4694Ma1.A00 = mka2;
        ((C4851Mci) 19I.A0F(c4694Ma1.A02)).A00(c4614MWo, c4694Ma1.A00);
        M2U m2u2 = c4694Ma1.A03;
        m2u2.A09.setOnClickListener(new ViewOnClickListenerC5439Mpu(0, hFd, fbUserSession, c4694Ma1));
        if (18k.A1Y(1B2.A06(), 72339451267057977L)) {
            m2u2.A02 = new C4615MWp(c4694Ma1);
        }
    }

    public void A0u(1PS r6, 1Oh r7, Object obj) {
        M2U m2u = (M2U) obj;
        FbUserSession fbUserSession = this.A03;
        Ckh ckh = this.A05;
        Uri uri = this.A02;
        18m.A1C(m2u, fbUserSession, ckh);
        csz.A0q(uri, 4);
        M2U.A01(m2u, (short) 4);
        C4694Ma1 c4694Ma1 = new C4694Ma1(fbUserSession, m2u);
        if (18k.A1Y(1B2.A06(), 72339451267123514L)) {
            if (c4694Ma1.A00 == null) {
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                MKA mka = new MKA();
                mka.A01 = uri;
                Uri uri2 = Uri.EMPTY;
                csz.A0b(uri2);
                mka.A00 = uri2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4694Ma1.A00 = mka;
            }
            C4851Mci c4851Mci = (C4851Mci) 19I.A0F(c4694Ma1.A02);
            MKA mka2 = c4694Ma1.A00;
            if (mka2 == null) {
                throw 001.A0P();
            }
            c4851Mci.A01(mka2);
            c4694Ma1.A00((C4851Mci) 19I.A0F(c4694Ma1.A02));
        }
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean implementsShouldUpdate() {
        return true;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3721Lxg c3721Lxg = (C3721Lxg) r5;
                Ckh ckh = this.A05;
                Ckh ckh2 = c3721Lxg.A05;
                if (ckh != null) {
                    if (ckh.equals(ckh2)) {
                    }
                } else if (ckh2 != null) {
                    return false;
                }
                Uri uri = this.A02;
                Uri uri2 = c3721Lxg.A02;
                if (uri != null) {
                    if (!uri.equals(uri2)) {
                        return false;
                    }
                } else if (uri2 != null) {
                    return false;
                }
                if (this.A00 == c3721Lxg.A00) {
                    FbUserSession fbUserSession = this.A03;
                    FbUserSession fbUserSession2 = c3721Lxg.A03;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    Message message = this.A04;
                    Message message2 = c3721Lxg.A04;
                    if (message != null) {
                        if (!message.equals(message2)) {
                            return false;
                        }
                    } else if (message2 != null) {
                        return false;
                    }
                    if (this.A01 != c3721Lxg.A01) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean isPureRender() {
        return true;
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        return new M2U(context);
    }

    public boolean shouldUpdate(1Jx r8, 2vS r9, 1Jx r10, 2vS r11) {
        C3721Lxg c3721Lxg = (C3721Lxg) r8;
        C3721Lxg c3721Lxg2 = (C3721Lxg) r10;
        return (csz.areEqual(c3721Lxg == null ? null : c3721Lxg.A02, c3721Lxg2 == null ? null : c3721Lxg2.A02) && csz.areEqual(c3721Lxg == null ? null : Integer.valueOf(c3721Lxg.A01), c3721Lxg2 == null ? null : Integer.valueOf(c3721Lxg2.A01)) && csz.areEqual(c3721Lxg == null ? null : c3721Lxg.A04, c3721Lxg2 != null ? c3721Lxg2.A04 : null)) ? false : true;
    }
}
