package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.msys.thread.xma.topicsubscription.TopicSubscriptionDigestBottomSheet;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.payments.p2m.attachreceipt.photopicker.AttachReceiptPhotoPickerActivity;

/* JADX INFO: renamed from: X.Mpt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnClickListenerC5438Mpt implements View.OnClickListener {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public ViewOnClickListenerC5438Mpt(int i, int i2, Object obj, Object obj2) {
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        ImageView imageView;
        int i2;
        ImageView imageView2;
        ImageView imageView3;
        switch (this.$t) {
            case 0:
                iA05 = 05s.A05(-38685703);
                TopicSubscriptionDigestBottomSheet topicSubscriptionDigestBottomSheet = (TopicSubscriptionDigestBottomSheet) this.A02;
                Bundle bundle = ((Fragment) topicSubscriptionDigestBottomSheet).mArguments;
                String strValueOf = null;
                if (bundle != null) {
                    long j = bundle.getLong("subscription_id", 0L);
                    if (Long.valueOf(j).longValue() != 0) {
                        strValueOf = String.valueOf(j);
                    }
                }
                C5227Mk6 c5227Mk6A03 = TopicSubscriptionDigestBottomSheet.A03(topicSubscriptionDigestBottomSheet);
                if (c5227Mk6A03 != null) {
                    C5227Mk6.A00(c5227Mk6A03, null, null, Integer.valueOf(this.A00), strValueOf, null, 131, 0);
                }
                String str = ((C2420Lbh) this.A01).A03;
                Context context = topicSubscriptionDigestBottomSheet.getContext();
                if (context != null) {
                    Uri uriA04 = null;
                    try {
                        try {
                            uriA04 = 09E.A04(str);
                            break;
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        if (uriA04 != null) {
                            ((6jQ) 19I.A0F(topicSubscriptionDigestBottomSheet.A04)).A03(context, uriA04, ((BaseMigBottomSheetDialogFragment) topicSubscriptionDigestBottomSheet).fbUserSession);
                        }
                    } catch (Exception e) {
                        0sS.A0I("TopicSubscriptionDigestBottomSheet", "Failed to open source URL", e);
                    }
                }
                i = 1927866409;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                iA05 = 05s.A05(-16898403);
                QSI qsi = (QSI) this.A02;
                csz.A0p(view);
                QSI.A02(view, qsi, (MsgrQuicksnapAudienceList) this.A01, this.A00);
                i = -677159539;
                break;
            default:
                iA05 = 05s.A05(-416093170);
                LE3 le3 = (LE3) this.A02;
                LEW lew = le3.A03;
                String str2 = null;
                LEW lew2 = (LEW) this.A01;
                if (lew != null) {
                    boolean zEquals = lew.equals(lew2);
                    LEW lew3 = le3.A03;
                    if (zEquals) {
                        if (lew3 != null && (imageView3 = lew3.A00) != null) {
                            imageView3.setVisibility(8);
                        }
                        le3.A03 = null;
                        le3.A00 = -1;
                    } else {
                        if (lew3 != null && (imageView2 = lew3.A00) != null) {
                            imageView2.setVisibility(8);
                        }
                        le3.A03 = lew2;
                        imageView = lew2.A00;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        i2 = this.A00;
                        le3.A00 = i2;
                        if (i2 >= 0 && i2 < le3.A04.size()) {
                            str2 = (String) le3.A04.get(le3.A00);
                        }
                    }
                } else {
                    le3.A03 = lew2;
                    imageView = lew2.A00;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    i2 = this.A00;
                    le3.A00 = i2;
                    if (i2 >= 0) {
                        str2 = (String) le3.A04.get(le3.A00);
                    }
                }
                InterfaceC6661NQg interfaceC6661NQg = le3.A02.A00.A01;
                if (interfaceC6661NQg != null) {
                    ((AttachReceiptPhotoPickerActivity) interfaceC6661NQg).A00 = str2;
                }
                i = -1837749355;
                break;
        }
        05s.A0B(i, iA05);
    }
}
