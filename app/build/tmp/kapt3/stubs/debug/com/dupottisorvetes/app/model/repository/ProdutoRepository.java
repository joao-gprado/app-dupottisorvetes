package com.dupottisorvetes.app.model.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n\u00a8\u0006\u001a"}, d2 = {"Lcom/dupottisorvetes/app/model/repository/ProdutoRepository;", "", "produtoDao", "Lcom/dupottisorvetes/app/model/dao/ProdutoDao;", "(Lcom/dupottisorvetes/app/model/dao/ProdutoDao;)V", "produtosDisponiveis", "Landroidx/lifecycle/LiveData;", "", "Lcom/dupottisorvetes/app/model/Produto;", "getProdutosDisponiveis", "()Landroidx/lifecycle/LiveData;", "todosProdutos", "getTodosProdutos", "atualizar", "", "produto", "(Lcom/dupottisorvetes/app/model/Produto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buscarPorId", "produtoId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buscarPorSabor", "sabor", "", "deletar", "inserir", "app_debug"})
public final class ProdutoRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.dupottisorvetes.app.model.dao.ProdutoDao produtoDao = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> todosProdutos = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> produtosDisponiveis = null;
    
    public ProdutoRepository(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.dao.ProdutoDao produtoDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> getTodosProdutos() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> getProdutosDisponiveis() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object inserir(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object atualizar(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deletar(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object buscarPorId(long produtoId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.dupottisorvetes.app.model.Produto> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> buscarPorSabor(@org.jetbrains.annotations.NotNull()
    java.lang.String sabor) {
        return null;
    }
}