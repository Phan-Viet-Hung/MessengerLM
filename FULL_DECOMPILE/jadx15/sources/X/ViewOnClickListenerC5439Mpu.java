package X;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import app.hushmessenger.extension.TonePalette;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import com.facebook.payments.checkout.errors.model.CallToAction;
import com.google.common.base.Throwables;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: X.Mpu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnClickListenerC5439Mpu implements View.OnClickListener {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public ViewOnClickListenerC5439Mpu(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        IllegalStateException illegalStateExceptionA0Q;
        int i2;
        Integer num;
        Integer num2;
        switch (this.$t) {
            case 0:
                iA05 = 05s.A05(-1064011557);
                C4694Ma1 c4694Ma1 = (C4694Ma1) this.A02;
                C4851Mci c4851Mci = (C4851Mci) 19I.A0F(c4694Ma1.A02);
                MKA mka = c4694Ma1.A00;
                if (mka != null) {
                    if (!c4851Mci.A03(mka)) {
                        M2U m2u = c4694Ma1.A03;
                        synchronized (m2u) {
                            if (m2u.A03 != null) {
                                M2U.A01(m2u, (short) 4);
                            }
                            int iA00 = 0QM.A00();
                            m2u.A03 = Integer.valueOf(iA00);
                            19I.A0D(m2u.A07).markerStart(385615800, iA00);
                        }
                    }
                    C4851Mci c4851Mci2 = (C4851Mci) 19I.A0F(c4694Ma1.A02);
                    MKA mka2 = c4694Ma1.A00;
                    if (mka2 != null) {
                        C5401Mnl c5401Mnl = c4851Mci2.A00;
                        if (c5401Mnl == null) {
                            c5401Mnl = (C5401Mnl) 195.A02(131414);
                            c4851Mci2.A00 = c5401Mnl;
                        }
                        csz.A0p(c5401Mnl);
                        Uri uri = mka2.A01;
                        csz.A0q(uri, 0);
                        if (!uri.equals(c5401Mnl.A00) || (num = c5401Mnl.A01) == (num2 = 0Rv.A0C)) {
                            C5401Mnl.A02(c5401Mnl);
                            c5401Mnl.A0A.clear();
                            c5401Mnl.A00 = uri;
                            Set set = c5401Mnl.A09;
                            set.add(c4851Mci2);
                            C5401Mnl.A04(c5401Mnl, 0Rv.A0N);
                            try {
                                MediaPlayer mediaPlayerA00 = C5401Mnl.A00(c5401Mnl);
                                c5401Mnl.A03 = false;
                                mediaPlayerA00.reset();
                                Uri uri2 = c5401Mnl.A00;
                                if (uri2 != null) {
                                    try {
                                        mediaPlayerA00.setDataSource(c5401Mnl.A05, uri2);
                                    } catch (IllegalStateException unused) {
                                        mediaPlayerA00.reset();
                                        Context context = c5401Mnl.A05;
                                        Uri uri3 = c5401Mnl.A00;
                                        csz.A0p(uri3);
                                        mediaPlayerA00.setDataSource(context, uri3);
                                    }
                                    mediaPlayerA00.setAudioStreamType(3);
                                    mediaPlayerA00.setOnPreparedListener(c5401Mnl);
                                    mediaPlayerA00.setOnCompletionListener(c5401Mnl);
                                    mediaPlayerA00.setOnErrorListener(c5401Mnl);
                                    mediaPlayerA00.prepareAsync();
                                }
                            } catch (Exception e) {
                                Throwables.getStackTraceAsString(e);
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    it.next();
                                }
                            }
                            break;
                        } else if (num == 0Rv.A00) {
                            c5401Mnl.A06();
                        } else if (num == 0Rv.A0N) {
                            C5401Mnl.A04(c5401Mnl, num2);
                            C5401Mnl.A00(c5401Mnl).setOnPreparedListener(null);
                        } else {
                            C5401Mnl.A01(c5401Mnl);
                        }
                        ((View.OnClickListener) this.A00).onClick(view);
                        i = -1733567405;
                    } else {
                        illegalStateExceptionA0Q = 001.A0Q("Required value was null.");
                        i2 = 2105538845;
                    }
                    break;
                } else {
                    illegalStateExceptionA0Q = 001.A0Q("Required value was null.");
                    i2 = 267651746;
                }
                05s.A0B(i2, iA05);
                throw illegalStateExceptionA0Q;
            case TonePalette.NEUTRAL /* 1 */:
                iA05 = 05s.A05(-2106623479);
                PaymentsErrorActionDialog paymentsErrorActionDialog = (PaymentsErrorActionDialog) this.A00;
                CallToAction callToAction = (CallToAction) this.A02;
                PaymentsErrorActionDialog.A05((Button) this.A01, paymentsErrorActionDialog, callToAction.A00(), callToAction.A01);
                i = 1659906599;
                break;
            default:
                iA05 = 05s.A05(490442435);
                PaymentsErrorActionDialog paymentsErrorActionDialog2 = (PaymentsErrorActionDialog) this.A00;
                CallToAction callToAction2 = (CallToAction) this.A02;
                PaymentsErrorActionDialog.A05((Button) this.A01, paymentsErrorActionDialog2, callToAction2.A00(), callToAction2.A01);
                i = 1361552039;
                break;
        }
        05s.A0B(i, iA05);
    }
}
