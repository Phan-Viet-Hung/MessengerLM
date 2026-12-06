package com.facebook.messaging.communitymessaging.communitynotificationsettings.msys.repo;

import X.04M;
import X.0sS;
import X.18k;
import X.19I;
import X.1HI;
import X.5Bx;
import X.JOE;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.msys.repo.local.CommunityNotificationSettingLocalDataSource;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.msys.repo.remote.CommunityNotificationSettingRemoteDataSource;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.communitymessaging.communitynotificationsettings.msys.repo.CommunityNotificationSettingRepository$updateNotificationSetting$1", f = "CommunityNotificationSettingRepository.kt", l = {38, 45}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class CommunityNotificationSettingRepository$updateNotificationSetting$1 extends Vuz implements fum {
    public final /* synthetic */ long $communityId;
    public final /* synthetic */ Long $fbGroupId;
    public final /* synthetic */ int $notificationSetting;
    public final /* synthetic */ Function1 $onFailure;
    public final /* synthetic */ Function0 $onSuccess;
    public final /* synthetic */ long $resolvedFbGroupId;
    public int label;
    public final /* synthetic */ JOE this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityNotificationSettingRepository$updateNotificationSetting$1(JOE joe, Long l, 5Bx r4, Function0 function0, Function1 function1, int i, long j, long j2) {
        super(2, r4);
        this.this$0 = joe;
        this.$communityId = j;
        this.$resolvedFbGroupId = j2;
        this.$notificationSetting = i;
        this.$fbGroupId = l;
        this.$onSuccess = function0;
        this.$onFailure = function1;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        JOE joe = this.this$0;
        long j = this.$communityId;
        long j2 = this.$resolvedFbGroupId;
        return new CommunityNotificationSettingRepository$updateNotificationSetting$1(joe, this.$fbGroupId, r13, this.$onSuccess, this.$onFailure, this.$notificationSetting, j, j2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[Catch: Exception -> 0x0058, CancellationException -> 0x0069, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0069, Exception -> 0x0058, blocks: (B:17:0x004d, B:18:0x0050, B:20:0x0054, B:13:0x0031, B:14:0x0034, B:10:0x0018), top: B:29:0x0009 }] */
    public final Object invokeSuspend(Object obj) {
        Function0 function0;
        1HI r1 = 1HI.A02;
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    04M.A01(obj);
                } else {
                    if (i != 2) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                }
                function0 = this.$onSuccess;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
            04M.A01(obj);
            CommunityNotificationSettingLocalDataSource communityNotificationSettingLocalDataSource = (CommunityNotificationSettingLocalDataSource) 19I.A0F(this.this$0.A01);
            long j = this.$communityId;
            long j2 = this.$resolvedFbGroupId;
            int i2 = this.$notificationSetting;
            this.label = 1;
            if (communityNotificationSettingLocalDataSource.A00(this, i2, j, j2) == r1) {
                return r1;
            }
            CommunityNotificationSettingRemoteDataSource communityNotificationSettingRemoteDataSource = (CommunityNotificationSettingRemoteDataSource) 19I.A0F(this.this$0.A02);
            long j3 = this.$communityId;
            int i3 = this.$notificationSetting;
            Long l = this.$fbGroupId;
            this.label = 2;
            if (communityNotificationSettingRemoteDataSource.A00(l, this, i3, j3) == r1) {
                return r1;
            }
            function0 = this.$onSuccess;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            0sS.A0H("CommunityNotificationSettingRepository", "updateNotificationSetting: failed", e2);
            Function1 function1 = this.$onFailure;
            if (function1 != null) {
                function1.invoke(e2);
            }
        }
        return Unit.INSTANCE;
    }
}
