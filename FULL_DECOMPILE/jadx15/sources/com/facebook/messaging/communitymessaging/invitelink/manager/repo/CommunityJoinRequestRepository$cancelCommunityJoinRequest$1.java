package com.facebook.messaging.communitymessaging.invitelink.manager.repo;

import X.04J;
import X.04K;
import X.04M;
import X.0sS;
import X.18k;
import X.19I;
import X.1EX;
import X.1G9;
import X.1HI;
import X.3CK;
import X.4HW;
import X.5Bx;
import X.Dhs;
import X.Dhu;
import X.EMP;
import X.IoS;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.invitelink.manager.repo.local.CommunityJoinRequestLocalDataSource;
import com.facebook.messaging.communitymessaging.invitelink.manager.repo.remote.CommunityJoinRequestRemoteDataSource;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.communitymessaging.invitelink.manager.repo.CommunityJoinRequestRepository$cancelCommunityJoinRequest$1", f = "CommunityJoinRequestRepository.kt", l = {42, 51, 60, 68}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class CommunityJoinRequestRepository$cancelCommunityJoinRequest$1 extends Vuz implements fum {
    public final /* synthetic */ long $communityId;
    public final /* synthetic */ Function1 $onFailure;
    public final /* synthetic */ Function0 $onSuccess;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ EMP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityJoinRequestRepository$cancelCommunityJoinRequest$1(EMP emp, 5Bx r3, Function0 function0, Function1 function1, long j) {
        super(2, r3);
        this.this$0 = emp;
        this.$communityId = j;
        this.$onSuccess = function0;
        this.$onFailure = function1;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        CommunityJoinRequestRepository$cancelCommunityJoinRequest$1 communityJoinRequestRepository$cancelCommunityJoinRequest$1 = new CommunityJoinRequestRepository$cancelCommunityJoinRequest$1(this.this$0, r9, this.$onSuccess, this.$onFailure, this.$communityId);
        communityJoinRequestRepository$cancelCommunityJoinRequest$1.L$0 = obj;
        return communityJoinRequestRepository$cancelCommunityJoinRequest$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA1C;
        Function0 function0;
        3CK r7;
        Dhs dhs;
        Function1 function1;
        Throwable thA00;
        Throwable runtimeException;
        3CK r2;
        Dhu dhu;
        EMP emp;
        Object objA00 = obj;
        1HI r5 = 1HI.A02;
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    emp = (EMP) this.L$1;
                    04M.A01(objA00);
                } else if (i == 2) {
                    04M.A01(objA00);
                    objA1C = Unit.INSTANCE;
                    function0 = this.$onSuccess;
                    if (!(objA1C instanceof 04K)) {
                        r7 = 1EX.A01();
                        dhs = new Dhs(function0, (5Bx) null, 32);
                        this.L$0 = null;
                        this.L$1 = objA1C;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 3;
                        if (1G9.A00(this, r7, dhs) == r5) {
                            return r5;
                        }
                    }
                    function1 = this.$onFailure;
                    thA00 = 04J.A00(objA1C);
                    if (thA00 != null) {
                        if (thA00 instanceof CancellationException) {
                            throw thA00;
                        }
                        0sS.A0H("CommunityJoinRequestRepository", "cancelCommunityJoinRequest: failed", thA00);
                        if (thA00 instanceof Exception) {
                            runtimeException = thA00;
                        } else {
                            runtimeException = null;
                        }
                        if (runtimeException == null) {
                            runtimeException = new RuntimeException(thA00);
                        }
                        r2 = 1EX.A01();
                        dhu = new Dhu(runtimeException, function1, (5Bx) null, 36);
                        this.L$0 = null;
                        this.L$1 = objA1C;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 4;
                        if (1G9.A00(this, r2, dhu) == r5) {
                            return r5;
                        }
                    }
                } else if (i == 3) {
                    objA1C = this.L$1;
                    04M.A01(objA00);
                    function1 = this.$onFailure;
                    thA00 = 04J.A00(objA1C);
                    if (thA00 != null) {
                        if (thA00 instanceof CancellationException) {
                            throw thA00;
                        }
                        0sS.A0H("CommunityJoinRequestRepository", "cancelCommunityJoinRequest: failed", thA00);
                        if (thA00 instanceof Exception) {
                            runtimeException = thA00;
                        } else {
                            runtimeException = null;
                        }
                        if (runtimeException == null) {
                            runtimeException = new RuntimeException(thA00);
                        }
                        r2 = 1EX.A01();
                        dhu = new Dhu(runtimeException, function1, (5Bx) null, 36);
                        this.L$0 = null;
                        this.L$1 = objA1C;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 4;
                        if (1G9.A00(this, r2, dhu) == r5) {
                            return r5;
                        }
                    }
                } else {
                    if (i != 4) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                }
                return Unit.INSTANCE;
            }
            04M.A01(objA00);
            emp = this.this$0;
            long j = this.$communityId;
            CommunityJoinRequestRemoteDataSource communityJoinRequestRemoteDataSource = (CommunityJoinRequestRemoteDataSource) 19I.A0F(emp.A02);
            this.L$0 = null;
            this.L$1 = emp;
            this.L$2 = null;
            this.label = 1;
            objA00 = communityJoinRequestRemoteDataSource.A00(this, j);
            if (objA00 == r5) {
                return r5;
            }
            IoS ioS = (IoS) objA00;
            Long l = ioS.A02;
            Integer num = ioS.A01;
            Integer num2 = ioS.A00;
            if (l != null && num != null && num2 != null) {
                CommunityJoinRequestLocalDataSource communityJoinRequestLocalDataSource = (CommunityJoinRequestLocalDataSource) 19I.A0F(emp.A01);
                long jLongValue = l.longValue();
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.label = 2;
                if (communityJoinRequestLocalDataSource.A02(this, iIntValue, iIntValue2, jLongValue) == r5) {
                    return r5;
                }
            }
            objA1C = Unit.INSTANCE;
        } catch (Throwable th) {
            objA1C = 4HW.A1C(th);
        }
        function0 = this.$onSuccess;
        if (!(objA1C instanceof 04K)) {
            r7 = 1EX.A01();
            dhs = new Dhs(function0, (5Bx) null, 32);
            this.L$0 = null;
            this.L$1 = objA1C;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.label = 3;
            if (1G9.A00(this, r7, dhs) == r5) {
                return r5;
            }
        }
        function1 = this.$onFailure;
        thA00 = 04J.A00(objA1C);
        if (thA00 != null) {
            if (thA00 instanceof CancellationException) {
                throw thA00;
            }
            0sS.A0H("CommunityJoinRequestRepository", "cancelCommunityJoinRequest: failed", thA00);
            if (thA00 instanceof Exception) {
                runtimeException = thA00;
            } else {
                runtimeException = null;
            }
            if (runtimeException == null) {
                runtimeException = new RuntimeException(thA00);
            }
            r2 = 1EX.A01();
            dhu = new Dhu(runtimeException, function1, (5Bx) null, 36);
            this.L$0 = null;
            this.L$1 = objA1C;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.label = 4;
            if (1G9.A00(this, r2, dhu) == r5) {
                return r5;
            }
        }
        return Unit.INSTANCE;
    }
}
