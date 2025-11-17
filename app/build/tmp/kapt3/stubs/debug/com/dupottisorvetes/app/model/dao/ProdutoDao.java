package com.dupottisorvetes.app.model.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u000f\u001a\u00020\u0010H\'J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0014"}, d2 = {"Lcom/dupottisorvetes/app/model/dao/ProdutoDao;", "", "atualizar", "", "produto", "Lcom/dupottisorvetes/app/model/Produto;", "(Lcom/dupottisorvetes/app/model/Produto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buscarDisponiveis", "Landroidx/lifecycle/LiveData;", "", "buscarPorId", "produtoId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buscarPorSabor", "sabor", "", "buscarTodos", "deletar", "inserir", "app_debug"})
@androidx.room.Dao()
public abstract interface ProdutoDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object inserir(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object atualizar(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deletar(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM produtos WHERE id = :produtoId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object buscarPorId(long produtoId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.dupottisorvetes.app.model.Produto> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM produtos WHERE disponivel = 1 ORDER BY nome ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> buscarDisponiveis();
    
    @androidx.room.Query(value = "SELECT * FROM produtos ORDER BY nome ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> buscarTodos();
    
    @androidx.room.Query(value = "SELECT * FROM produtos WHERE sabor LIKE \'%\' || :sabor || \'%\'")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> buscarPorSabor(@org.jetbrains.annotations.NotNull()
    java.lang.String sabor);
}