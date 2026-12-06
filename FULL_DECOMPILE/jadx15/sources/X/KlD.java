package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlD extends Vuw implements Function0 {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlD(Context context, Intent intent, FbUserSession fbUserSession, InterfaceC0726Kod interfaceC0726Kod, K64 k64, 2sH r7, ThreadSummary threadSummary, int i, long j, long j2) {
        super(0);
        this.$t = i;
        this.A08 = k64;
        this.A05 = fbUserSession;
        this.A06 = intent;
        this.A07 = threadSummary;
        this.A01 = j;
        this.A00 = j2;
        this.A02 = interfaceC0726Kod;
        this.A04 = context;
        this.A03 = r7;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:103:0x020a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x0065  */
    /* JADX WARN: Code duplicated, block: B:13:0x006f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0078  */
    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0195  */
    /* JADX WARN: Code duplicated, block: B:58:0x019e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01de  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0201  */
    /* JADX WARN: Code duplicated, block: B:86:0x0205  */
    /* JADX WARN: Code duplicated, block: B:89:0x0215 A[Catch: Exception -> 0x0218, TRY_LEAVE, TryCatch #0 {Exception -> 0x0218, blocks: (B:87:0x020a, B:89:0x0215), top: B:103:0x020a }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0222  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227  */
    /* JADX WARN: Code duplicated, block: B:93:0x022c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0231  */
    /* JADX WARN: Code duplicated, block: B:95:0x0236  */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01cc, please report this as an issue */
    public /* bridge */ /* synthetic */ Object invoke() throws 0Up {
        7HF r0;
        String string;
        String queryParameter;
        CharSequence charSequenceA0Y;
        7HF serializableExtra;
        7HF r10;
        int iOrdinal;
        String str;
        java.util.Map mapA03;
        K64 k64 = (K64) this.A08;
        FbUserSession fbUserSession = (FbUserSession) this.A05;
        Intent intent = (Intent) this.A06;
        ThreadKey threadKeyA0S = 18k.A0S((ThreadSummary) this.A07);
        long j = this.A01;
        long j2 = this.A00;
        InterfaceC0726Kod interfaceC0726Kod = (InterfaceC0726Kod) this.A02;
        2sH r1 = (2sH) this.A03;
        K3q k3q = (K3q) 190.A03(115292);
        String strValueOf = String.valueOf(j2);
        String strValueOf2 = String.valueOf(j);
        long jA12 = threadKeyA0S.A12();
        String strValueOf3 = String.valueOf(jA12);
        CommunityMessagingLoggerModel parcelableExtra = intent.getParcelableExtra("logger");
        if (parcelableExtra == null) {
            String stringExtra = intent.getStringExtra("source");
            if (stringExtra == null || QJX.A19(stringExtra)) {
                Uri data = intent.getData();
                string = null;
                if (data != null && (queryParameter = data.getQueryParameter("source")) != null && !QJX.A19(queryParameter)) {
                    charSequenceA0Y = QJX.A0Y(queryParameter);
                }
                if (string != null) {
                    str = string;
                    if (!K64.A0B.contains(string)) {
                        if ("jewel_notif".equals(string)) {
                            str = "jewel_notification";
                        } else {
                            switch (A0n.A00(string).intValue()) {
                                case 0:
                                    str = "channel_open_channel_list";
                                    break;
                                case TonePalette.NEUTRAL /* 1 */:
                                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                    if (!intent.getBooleanExtra("from_notification", false)) {
                                        serializableExtra = 7HF.A1O;
                                    } else {
                                        try {
                                            serializableExtra = intent.getSerializableExtra("extra_thread_view_source");
                                            if (serializableExtra == null) {
                                                serializableExtra = 7HF.A1S;
                                            }
                                        } catch (Exception unused) {
                                            0sS.A0G("CommunityChannelsThreadViewOpener", "Failed to parse thread view source");
                                            serializableExtra = 7HF.A1S;
                                        }
                                    }
                                    r10 = 7HF.A1S;
                                    if (serializableExtra == r10) {
                                        Uri data2 = intent.getData();
                                        serializableExtra = 7oQ.A01(r10, data2 != null ? data2.getQueryParameter("extra_thread_view_source") : null);
                                    }
                                    iOrdinal = serializableExtra.ordinal();
                                    if (iOrdinal != 24) {
                                        str = "channel_open_channel_list";
                                    } else if (iOrdinal != 29) {
                                        str = "messenger_inbox";
                                    } else if (iOrdinal != 125) {
                                        str = "mib_inbox";
                                    } else if (iOrdinal != 73) {
                                        str = "jewel_notification";
                                    } else if (iOrdinal != 80) {
                                        str = "notification";
                                    } else {
                                        str = "external";
                                    }
                                    break;
                                case 3:
                                    str = "notification";
                                    break;
                                case 4:
                                    str = "channel_creation_notification";
                                    break;
                                case 5:
                                    str = "friend_joined_community_chat_notification";
                                    break;
                                case 6:
                                    str = "trending_notification";
                                    break;
                                case 7:
                                    str = "direct_invite_notification";
                                    break;
                                default:
                                    throw 18k.A1A();
                            }
                        }
                    }
                    string = null;
                } else {
                    if (!intent.getBooleanExtra("from_notification", false)) {
                        serializableExtra = 7HF.A1O;
                    } else {
                        serializableExtra = intent.getSerializableExtra("extra_thread_view_source");
                        if (serializableExtra == null) {
                            serializableExtra = 7HF.A1S;
                        }
                    }
                    r10 = 7HF.A1S;
                    if (serializableExtra == r10) {
                        Uri data3 = intent.getData();
                        serializableExtra = 7oQ.A01(r10, data3 != null ? data3.getQueryParameter("extra_thread_view_source") : null);
                    }
                    iOrdinal = serializableExtra.ordinal();
                    if (iOrdinal != 24) {
                        str = "channel_open_channel_list";
                    } else if (iOrdinal != 29) {
                        str = "messenger_inbox";
                    } else if (iOrdinal != 125) {
                        str = "mib_inbox";
                    } else if (iOrdinal != 73) {
                        str = "jewel_notification";
                    } else if (iOrdinal != 80) {
                        str = "external";
                    } else {
                        str = "notification";
                    }
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (string == null) {
                    mapA03 = null;
                } else {
                    mapA03 = 39C.A03("raw_source", string);
                }
                parcelableExtra = new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf, strValueOf2, strValueOf3, (String) null, str, "messenger", "thread_open", (String) null, (String) null, mapA03);
            } else {
                charSequenceA0Y = QJX.A0Y(stringExtra);
            }
            string = charSequenceA0Y.toString();
            if (string != null) {
                str = string;
                if (!K64.A0B.contains(string)) {
                    if ("jewel_notif".equals(string)) {
                        str = "jewel_notification";
                    } else {
                        switch (A0n.A00(string).intValue()) {
                            case 0:
                                str = "channel_open_channel_list";
                                break;
                            case TonePalette.NEUTRAL /* 1 */:
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                                if (!intent.getBooleanExtra("from_notification", false)) {
                                    serializableExtra = intent.getSerializableExtra("extra_thread_view_source");
                                    if (serializableExtra == null) {
                                        serializableExtra = 7HF.A1S;
                                    }
                                } else {
                                    serializableExtra = 7HF.A1O;
                                }
                                r10 = 7HF.A1S;
                                if (serializableExtra == r10) {
                                    Uri data4 = intent.getData();
                                    serializableExtra = 7oQ.A01(r10, data4 != null ? data4.getQueryParameter("extra_thread_view_source") : null);
                                }
                                iOrdinal = serializableExtra.ordinal();
                                if (iOrdinal != 24) {
                                    str = "channel_open_channel_list";
                                } else if (iOrdinal != 29) {
                                    str = "messenger_inbox";
                                } else if (iOrdinal != 125) {
                                    str = "mib_inbox";
                                } else if (iOrdinal != 73) {
                                    str = "jewel_notification";
                                } else if (iOrdinal != 80) {
                                    str = "notification";
                                } else {
                                    str = "external";
                                }
                                break;
                            case 3:
                                str = "notification";
                                break;
                            case 4:
                                str = "channel_creation_notification";
                                break;
                            case 5:
                                str = "friend_joined_community_chat_notification";
                                break;
                            case 6:
                                str = "trending_notification";
                                break;
                            case 7:
                                str = "direct_invite_notification";
                                break;
                            default:
                                throw 18k.A1A();
                        }
                    }
                }
                string = null;
            } else {
                if (!intent.getBooleanExtra("from_notification", false)) {
                    serializableExtra = 7HF.A1O;
                } else {
                    serializableExtra = intent.getSerializableExtra("extra_thread_view_source");
                    if (serializableExtra == null) {
                        serializableExtra = 7HF.A1S;
                    }
                }
                r10 = 7HF.A1S;
                if (serializableExtra == r10) {
                    Uri data5 = intent.getData();
                    serializableExtra = 7oQ.A01(r10, data5 != null ? data5.getQueryParameter("extra_thread_view_source") : null);
                }
                iOrdinal = serializableExtra.ordinal();
                if (iOrdinal != 24) {
                    str = "channel_open_channel_list";
                } else if (iOrdinal != 29) {
                    str = "messenger_inbox";
                } else if (iOrdinal != 125) {
                    str = "mib_inbox";
                } else if (iOrdinal != 73) {
                    str = "jewel_notification";
                } else if (iOrdinal != 80) {
                    str = "external";
                } else {
                    str = "notification";
                }
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (string == null) {
                mapA03 = null;
            } else {
                mapA03 = 39C.A03("raw_source", string);
            }
            parcelableExtra = new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf, strValueOf2, strValueOf3, (String) null, str, "messenger", "thread_open", (String) null, (String) null, mapA03);
        }
        k3q.A03(fbUserSession, parcelableExtra);
        CommunityMessagingNotificationsLoggerModel parcelableExtra2 = intent.getParcelableExtra("notifications_logger_model");
        if (parcelableExtra2 != null) {
            190.A03(114741);
            AWU.A00(fbUserSession, parcelableExtra2);
        }
        if (!intent.getBooleanExtra("from_notification", false)) {
            ((K3q) 190.A03(115292)).A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf, strValueOf2, strValueOf3, (String) null, "join_group_chat", "thread_invitation", "thread_join", (String) null, (String) null, (java.util.Map) null));
        }
        19I.A0H(k64.A05);
        ThreadKey threadKeyA08 = ThreadKey.A08(jA12);
        if (threadKeyA0S.A07 == 2Mq.A09) {
            threadKeyA08 = ThreadKey.A07(jA12);
        }
        String stringExtra2 = intent.getStringExtra(4HV.A00(153));
        Long lA1S = stringExtra2 != null ? Skh.A1S(stringExtra2) : null;
        5mI r3 = new 5mI();
        r3.A00(threadKeyA08);
        r3.A05 = j;
        r3.A0L = Long.valueOf(j2);
        r3.A0K = r1 != null ? Integer.valueOf(r1.value) : null;
        if (r1 == 2sH.A02) {
            r0 = 7HF.A0Y;
        } else if (intent.getBooleanExtra("from_notification", false)) {
            r0 = 7HF.A1O;
        } else {
            try {
                r0 = (7HF) intent.getSerializableExtra("extra_thread_view_source");
                if (r0 == null) {
                    r0 = 7HF.A1S;
                }
            } catch (Exception unused2) {
                0sS.A0G("CommunityChannelsThreadViewOpener", "Failed to parse thread view source");
                r0 = 7HF.A1S;
            }
        }
        r3.A0H = r0;
        r3.A0D = intent.getParcelableExtra(000.A00(30));
        String stringExtra3 = intent.getStringExtra(000.A00(786));
        r3.A0B = stringExtra3 != null ? NavigationTrigger.A05(stringExtra3) : null;
        r3.A0J = null;
        r3.A0E = intent.getParcelableExtra(4HV.A00(1416));
        if (lA1S != null) {
            r3.A06 = lA1S.longValue();
        }
        interfaceC0726Kod.Fu8(new ThreadViewParams(r3));
        return Unit.INSTANCE;
    }
}
