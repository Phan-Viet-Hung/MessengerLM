package com.facebook.messenger.plugins.mcidberrorhandlerplugin;

import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.mci.AccountSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class Sessionless {
    private void MCIDBErrorHandlerPluginImpl_MCIDBErrorHandlerHandleDBOpenFailureJNI(AccountSession accountSession, int i, MsysError msysError, MCIDBErrorHandlerPluginCallbacks.MCIDBErrorHandlerCompletionCallback mCIDBErrorHandlerCompletionCallback) {
        MCIDBErrorHandlerPluginImpl_MCIDBErrorHandlerHandleDBOpenFailure(accountSession, i, msysError, mCIDBErrorHandlerCompletionCallback);
    }

    private void MCIDBErrorHandlerPluginImpl_MCIDBErrorHandlerHandleSQLiteErrorCodeJNI(int i, String str) {
        MCIDBErrorHandlerPluginImpl_MCIDBErrorHandlerHandleSQLiteErrorCode(i, str);
    }

    public abstract void MCIDBErrorHandlerPluginImpl_MCIDBErrorHandlerHandleDBOpenFailure(AccountSession accountSession, int i, MsysError msysError, MCIDBErrorHandlerPluginCallbacks.MCIDBErrorHandlerCompletionCallback mCIDBErrorHandlerCompletionCallback);

    public abstract void MCIDBErrorHandlerPluginImpl_MCIDBErrorHandlerHandleSQLiteErrorCode(int i, String str);
}
