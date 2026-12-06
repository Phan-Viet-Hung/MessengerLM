package com.facebook.messaging.msys.pushnotifications.protobufparsing;

import X.04M;
import X.0V3;
import X.18k;
import X.18m;
import X.1CW;
import X.1Eu;
import X.1G9;
import X.1HI;
import X.2TV;
import X.5Bx;
import X.5Oq;
import X.5zU;
import X.7Yu;
import X.9Ku;
import X.HqR;
import X.Key;
import X.Vuz;
import X.dPs;
import X.dPu;
import X.dPw;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.Settings;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.msys.pushnotifications.protobufparsing.MsysNotificationParser$getThreadLevelResult$2", f = "MsysNotificationParser.kt", l = {286, 291}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MsysNotificationParser$getThreadLevelResult$2 extends Vuz implements fum {
    public final /* synthetic */ 0V3 $alignWithMsys;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ long $messageTimestampMs;
    public final /* synthetic */ Function1 $onSenderLoaded;
    public final /* synthetic */ String $senderId;
    public final /* synthetic */ ThreadKey $threadKey;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysNotificationParser$getThreadLevelResult$2(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str, 0V3 r6, 5Bx r7, Function1 function1, long j) {
        super(2, r7);
        this.$onSenderLoaded = function1;
        this.$alignWithMsys = r6;
        this.$messageTimestampMs = j;
        this.$threadKey = threadKey;
        this.$fbUserSession = fbUserSession;
        this.$senderId = str;
        this.$context = context;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        Function1 function1 = this.$onSenderLoaded;
        0V3 r5 = this.$alignWithMsys;
        long j = this.$messageTimestampMs;
        ThreadKey threadKey = this.$threadKey;
        MsysNotificationParser$getThreadLevelResult$2 msysNotificationParser$getThreadLevelResult$2 = new MsysNotificationParser$getThreadLevelResult$2(this.$context, this.$fbUserSession, threadKey, this.$senderId, r5, r12, function1, j);
        msysNotificationParser$getThreadLevelResult$2.L$0 = obj;
        return msysNotificationParser$getThreadLevelResult$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final Object invokeSuspend(Object obj) {
        5Oq r1;
        ThreadSummary threadSummary;
        String str;
        dPu dps;
        User user;
        1CW r5;
        9Ku r0;
        boolean z;
        boolean z2;
        5zU r6 = (5zU) this.L$0;
        1HI r4 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            HqR hqR = new HqR(this.$fbUserSession, this.$threadKey, (5Bx) null, 42);
            1Eu r2 = 1Eu.A00;
            7Yu r3 = 1G9.A02(r2, hqR, r6);
            r1 = 1G9.A02(r2, new Key(this.$context, this.$fbUserSession, this.$senderId, null, 7), r6);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = r1;
            this.label = 1;
            obj = r3.AQi(this);
            if (obj != r4) {
            }
            return r4;
        }
        if (i == 1) {
            r1 = (5Oq) this.L$2;
            04M.A01(obj);
        } else {
            if (i != 2) {
                throw 18k.A0i();
            }
            threadSummary = (ThreadSummary) this.L$3;
            04M.A01(obj);
        }
        user = (User) obj;
        if (user == null) {
            str = "sender_user_fetch_failed";
            dps = new dPs();
            ((dPs) dps).A00 = str;
        } else {
            this.$onSenderLoaded.invoke(user);
            r5 = (1CW) Settings.notificationFolder(threadSummary.A10);
            if (r5 != 1CW.A0V || r5 == 1CW.A0c) {
                r0 = 9Ku.A0n;
            } else if (r5 == 1CW.A0b) {
                r0 = 9Ku.A0h;
            } else {
                Capabilities capabilities = threadSummary.A0y;
                if (capabilities != null && capabilities.A00(340) && 18m.A1a(this.$alignWithMsys)) {
                    r0 = 9Ku.A0I;
                } else {
                    NotificationSetting notificationSettingA05 = threadSummary.A05();
                    boolean z3 = !notificationSettingA05.A03();
                    long j = this.$messageTimestampMs;
                    if (notificationSettingA05.A03) {
                        z = notificationSettingA05.A00 * 1000 >= j;
                    }
                    if (z != z3 && 18m.A1a(this.$alignWithMsys)) {
                        z3 = z;
                    }
                    if (z3) {
                        z2 = !Settings.quietChat(this.$threadKey);
                    } else {
                        Settings.loudChat(this.$threadKey);
                        z2 = false;
                    }
                    if (z2) {
                        r0 = 9Ku.A0q;
                    } else if (user.A01() != 2TV.A04) {
                        r0 = 9Ku.A0o;
                    } else {
                        if (this.$messageTimestampMs > threadSummary.A0C) {
                            if (r5 != 1CW.A0K) {
                                return dPw.A00;
                            }
                            return null;
                        }
                        r0 = 9Ku.A0r;
                    }
                }
            }
            dps = new dPu();
            dps.A00 = r0;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dps;
        ThreadSummary threadSummary2 = (ThreadSummary) obj;
        if (threadSummary2 != null) {
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = threadSummary2;
            this.label = 2;
            Object objAQi = r1.AQi(this);
            if (objAQi != r4) {
                threadSummary = threadSummary2;
                obj = objAQi;
                user = (User) obj;
                if (user == null) {
                    str = "sender_user_fetch_failed";
                } else {
                    this.$onSenderLoaded.invoke(user);
                    r5 = (1CW) Settings.notificationFolder(threadSummary.A10);
                    if (r5 != 1CW.A0V) {
                        r0 = 9Ku.A0n;
                    } else {
                        r0 = 9Ku.A0n;
                    }
                    dps = new dPu();
                    dps.A00 = r0;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dps;
            }
            return r4;
        }
        str = "thread_summary_fetch_failed";
        dps = new dPs();
        ((dPs) dps).A00 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dps;
    }
}
