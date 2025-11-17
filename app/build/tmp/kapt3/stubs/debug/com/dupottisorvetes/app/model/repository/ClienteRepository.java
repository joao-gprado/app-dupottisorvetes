package com.dupottisorvetes.app.model.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u001b\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u001c"}, d2 = {"Lcom/dupottisorvetes/app/model/repository/ClienteRepository;", "", "clienteDao", "Lcom/dupottisorvetes/app/model/dao/ClienteDao;", "(Lcom/dupottisorvetes/app/model/dao/ClienteDao;)V", "todosClientes", "Landroidx/lifecycle/LiveData;", "", "Lcom/dupottisorvetes/app/model/Cliente;", "getTodosClientes", "()Landroidx/lifecycle/LiveData;", "atualizar", "", "cliente", "(Lcom/dupottisorvetes/app/model/Cliente;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "autenticar", "email", "", "senha", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buscarPorEmail", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buscarPorId", "clienteId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletar", "inserir", "app_debug"})
public final class ClienteRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.dupottisorvetes.app.model.dao.ClienteDao clienteDao = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Cliente>> todosClientes = null;
    
    public ClienteRepository(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.dao.ClienteDao clienteDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Cliente>> getTodosClientes() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object inserir(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Cliente cliente, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object atualizar(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Cliente cliente, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deletar(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Cliente cliente, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object buscarPorId(long clienteId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.dupottisorvetes.app.model.Cliente> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object autenticar(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String senha, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.dupottisorvetes.app.model.Cliente> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object buscarPorEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.dupottisorvetes.app.model.Cliente> $completion) {
        return null;
    }
}