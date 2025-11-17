package com.dupottisorvetes.app.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fJ\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fR\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8F\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006 "}, d2 = {"Lcom/dupottisorvetes/app/viewmodel/ProdutoViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_inserirResult", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Result;", "", "allProdutos", "Landroidx/lifecycle/LiveData;", "", "Lcom/dupottisorvetes/app/model/Produto;", "getAllProdutos", "()Landroidx/lifecycle/LiveData;", "inserirResult", "getInserirResult", "produtosDisponiveis", "getProdutosDisponiveis", "repository", "Lcom/dupottisorvetes/app/model/repository/ProdutoRepository;", "todosProdutos", "getTodosProdutos", "atualizarProduto", "", "produto", "buscarPorSabor", "sabor", "", "deletarProduto", "inserirProduto", "insert", "app_debug"})
public final class ProdutoViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.dupottisorvetes.app.model.repository.ProdutoRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> todosProdutos = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> produtosDisponiveis = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<kotlin.Result<java.lang.Long>> _inserirResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<kotlin.Result<java.lang.Long>> inserirResult = null;
    
    public ProdutoViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> getTodosProdutos() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> getProdutosDisponiveis() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<kotlin.Result<java.lang.Long>> getInserirResult() {
        return null;
    }
    
    public final void inserirProduto(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto) {
    }
    
    public final void atualizarProduto(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto) {
    }
    
    public final void deletarProduto(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> buscarPorSabor(@org.jetbrains.annotations.NotNull()
    java.lang.String sabor) {
        return null;
    }
    
    public final void insert(@org.jetbrains.annotations.NotNull()
    com.dupottisorvetes.app.model.Produto produto) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.dupottisorvetes.app.model.Produto>> getAllProdutos() {
        return null;
    }
}