package X;

import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.messaging.photobucket.graphql.PhotoBucketUserEnabledRepository;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUU implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;

    public KUU(Function1 function1, int i, long j) {
        this.$t = i;
        if (2 - i != 0) {
            this.A01 = function1;
            this.A00 = j;
        } else {
            this.A00 = j;
            this.A01 = function1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        6BW r1;
        Number number;
        long jLongValue;
        2Ec r5;
        MutableLiveData mutableLiveData;
        short s;
        String string;
        switch (this.$t) {
            case 0:
                6BW r4 = Fv3.A0m(obj);
                if (r4 == null || 18k.A04(r4) == 0) {
                    return;
                }
                CommunityCreationStatus communityCreationStatus = (CommunityCreationStatus) 001.A0W(CommunityCreationStatus.A00, r4.resultSet.getInteger(0, 13));
                if (communityCreationStatus == null) {
                    communityCreationStatus = CommunityCreationStatus.A03;
                }
                int iOrdinal = communityCreationStatus.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            K1w k1w = (K1w) this.A01;
                            Fv6.A0E(k1w.A07).A00(k1w.A04, J0c.A00);
                            Integer nullableInteger = r4.resultSet.getNullableInteger(0, 6);
                            if (nullableInteger != null) {
                                s = nullableInteger.intValue() != 3370072 ? (short) 3 : (short) 4;
                            }
                            19I.A0D(((Jt6) 190.A03(115293)).A00).markerEnd(231282666, s);
                            return;
                        }
                        return;
                    }
                    Long nullableLong = r4.resultSet.getNullableLong(0, 1);
                    Long nullableLong2 = r4.resultSet.getNullableLong(0, 3);
                    String strA02 = 6BW.A02(r4, 0);
                    if (nullableLong != null) {
                        K1w k1w2 = (K1w) this.A01;
                        2Ec r6 = Fv6.A0E(k1w2.A07);
                        MutableLiveData mutableLiveData2 = k1w2.A04;
                        long jLongValue2 = nullableLong.longValue();
                        J0b j0b = new J0b();
                        j0b.A00 = jLongValue2;
                        j0b.A01 = nullableLong2;
                        j0b.A02 = strA02;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r6.A00(mutableLiveData2, j0b);
                    }
                    19I.A0D(((Jt6) 18w.A01(115293)).A00).markerEnd(231282666, (short) 2);
                    return;
                }
                K1w k1w3 = (K1w) this.A01;
                r5 = Fv6.A0E(k1w3.A07);
                mutableLiveData = k1w3.A04;
                jLongValue = this.A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                long j = this.A00;
                K1w k1w4 = (K1w) this.A01;
                if (j != k1w4.A00 || mailboxNullable == null || (number = (Number) mailboxNullable.value) == null) {
                    return;
                }
                jLongValue = number.longValue();
                K1w.A00(k1w4, jLongValue, j);
                r5 = Fv6.A0E(k1w4.A07);
                mutableLiveData = k1w4.A04;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Boolean bool = (Boolean) obj;
                if (!bool.booleanValue()) {
                    0sS.A0L("MontageViewerReactionUndoHelper", "Failed to remove story reaction %d", 18l.A1a(this.A00));
                }
                ANR.A1M(this.A01, bool);
                return;
            case 3:
                ((dQS) this.A01).A03(this.A00);
                return;
            case 4:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                Boolean boolValueOf = null;
                if (mailboxNullable2 != null && (r1 = (6BW) mailboxNullable2.value) != null && 18k.A04(r1) > 0) {
                    boolValueOf = Boolean.valueOf(Capabilities.A01.A05(new long[]{r1.resultSet.getLong(0, 0), r1.resultSet.getLong(0, 1)}).A00(115));
                }
                PhotoBucketUserEnabledRepository photoBucketUserEnabledRepository = (PhotoBucketUserEnabledRepository) this.A01;
                Object obj2 = photoBucketUserEnabledRepository.A07;
                long j2 = this.A00;
                synchronized (obj2) {
                    if (j2 == photoBucketUserEnabledRepository.A00) {
                        photoBucketUserEnabledRepository.A09.Fpa(boolValueOf);
                    }
                    break;
                }
                return;
            default:
                JnS jnS = (JnS) obj;
                Function1 function1 = (Function1) this.A01;
                String str = jnS.A03;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = jnS.A05;
                if (str3 == null) {
                    str3 = "";
                }
                Number number2 = jnS.A01;
                if (number2 != null && (string = number2.toString()) != null) {
                    str2 = string;
                }
                String str4 = jnS.A02;
                List listA10 = (str4 == null || str4.length() == 0) ? QJa.A00 : ANR.A10(str4, "\u001f");
                String str5 = jnS.A04;
                List listA11 = (str5 == null || str5.length() == 0) ? QJa.A00 : ANR.A10(str5, "\u001f");
                Boolean bool2 = jnS.A00;
                boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                String strValueOf = String.valueOf(this.A00);
                csz.A0g(listA10);
                csz.A0h(listA11);
                OHH ohh = new OHH();
                ohh.A03 = str;
                ohh.A01 = str3;
                ohh.A00 = str2;
                ohh.A05 = listA10;
                ohh.A04 = listA11;
                ohh.A06 = zBooleanValue;
                ohh.A02 = strValueOf;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(ohh);
                return;
        }
        J0a j0a = new J0a();
        j0a.A00 = jLongValue;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5.A00(mutableLiveData, j0a);
    }

    public KUU(Object obj, long j, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = j;
    }

    public KUU(K1w k1w, int i, long j) {
        this.$t = i;
        if (i != 0) {
            this.A00 = j;
            this.A01 = k1w;
        } else {
            this.A01 = k1w;
            this.A00 = j;
        }
    }
}
