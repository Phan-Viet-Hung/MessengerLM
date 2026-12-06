package X;

import android.os.Parcelable;
import android.support.v4.media.MediaMetadataCompat;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.payments.p2m.attachreceipt.models.BankAccountDetail;
import com.facebook.payments.p2m.attachreceipt.models.BankDetailsComponent;
import com.facebook.payments.p2m.attachreceipt.models.ConfirmButtonComponent;
import com.facebook.payments.p2m.attachreceipt.models.PhotoUploadComponent;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import com.facebook.payments.p2m.nux.model.P2mNuxValuePropModel;
import com.facebook.payments.ui.countdowntimer.model.PaymentsCountdownTimerParams;
import com.facebook.sharedinterfaces.gemstone.logging.GemstoneLoggingData;

/* JADX INFO: renamed from: X.Mnr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5407Mnr implements Parcelable.Creator {
    public final int $t;

    public C5407Mnr(int i) {
        this.$t = i;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01f3 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:155:0x02ce A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 A[DONT_GENERATE] */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r6.length() != 0) goto L35;
     */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel r11) {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C5407Mnr.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.$t) {
            case 0:
                return new MediaMetadataCompat[i];
            case TonePalette.NEUTRAL /* 1 */:
                return new MarketplaceThreadUserData[i];
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new BankAccountDetail[i];
            case 3:
                return new BankDetailsComponent[i];
            case 4:
                return new ConfirmButtonComponent[i];
            case 5:
                return new PhotoUploadComponent[i];
            case 6:
                return new McomThreadIds[i];
            case 7:
                return new P2mNuxModel[i];
            case 8:
                return new P2mNuxValuePropModel[i];
            case 9:
                return new PaymentsCountdownTimerParams[i];
            case 10:
                return new GemstoneLoggingData[i];
            default:
                return new Object[0];
        }
    }
}
