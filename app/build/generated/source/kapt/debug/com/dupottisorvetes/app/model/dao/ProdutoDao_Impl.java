package com.dupottisorvetes.app.model.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.dupottisorvetes.app.model.Produto;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@SuppressWarnings({"unchecked", "deprecation"})
public final class ProdutoDao_Impl implements ProdutoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Produto> __insertionAdapterOfProduto;

  private final EntityDeletionOrUpdateAdapter<Produto> __deletionAdapterOfProduto;

  private final EntityDeletionOrUpdateAdapter<Produto> __updateAdapterOfProduto;

  public ProdutoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfProduto = new EntityInsertionAdapter<Produto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `produtos` (`id`,`nome`,`sabor`,`preco`,`descricao`,`tamanho`,`disponivel`,`imagemUrl`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Produto entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNome() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNome());
        }
        if (entity.getSabor() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getSabor());
        }
        statement.bindDouble(4, entity.getPreco());
        if (entity.getDescricao() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDescricao());
        }
        if (entity.getTamanho() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getTamanho());
        }
        final int _tmp = entity.getDisponivel() ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.getImagemUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getImagemUrl());
        }
      }
    };
    this.__deletionAdapterOfProduto = new EntityDeletionOrUpdateAdapter<Produto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `produtos` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Produto entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfProduto = new EntityDeletionOrUpdateAdapter<Produto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `produtos` SET `id` = ?,`nome` = ?,`sabor` = ?,`preco` = ?,`descricao` = ?,`tamanho` = ?,`disponivel` = ?,`imagemUrl` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Produto entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNome() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNome());
        }
        if (entity.getSabor() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getSabor());
        }
        statement.bindDouble(4, entity.getPreco());
        if (entity.getDescricao() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDescricao());
        }
        if (entity.getTamanho() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getTamanho());
        }
        final int _tmp = entity.getDisponivel() ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.getImagemUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getImagemUrl());
        }
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object inserir(final Produto produto, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfProduto.insertAndReturnId(produto);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletar(final Produto produto, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfProduto.handle(produto);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object atualizar(final Produto produto, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfProduto.handle(produto);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object buscarPorId(final long produtoId, final Continuation<? super Produto> $completion) {
    final String _sql = "SELECT * FROM produtos WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, produtoId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Produto>() {
      @Override
      @Nullable
      public Produto call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
          final int _cursorIndexOfSabor = CursorUtil.getColumnIndexOrThrow(_cursor, "sabor");
          final int _cursorIndexOfPreco = CursorUtil.getColumnIndexOrThrow(_cursor, "preco");
          final int _cursorIndexOfDescricao = CursorUtil.getColumnIndexOrThrow(_cursor, "descricao");
          final int _cursorIndexOfTamanho = CursorUtil.getColumnIndexOrThrow(_cursor, "tamanho");
          final int _cursorIndexOfDisponivel = CursorUtil.getColumnIndexOrThrow(_cursor, "disponivel");
          final int _cursorIndexOfImagemUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imagemUrl");
          final Produto _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNome;
            if (_cursor.isNull(_cursorIndexOfNome)) {
              _tmpNome = null;
            } else {
              _tmpNome = _cursor.getString(_cursorIndexOfNome);
            }
            final String _tmpSabor;
            if (_cursor.isNull(_cursorIndexOfSabor)) {
              _tmpSabor = null;
            } else {
              _tmpSabor = _cursor.getString(_cursorIndexOfSabor);
            }
            final double _tmpPreco;
            _tmpPreco = _cursor.getDouble(_cursorIndexOfPreco);
            final String _tmpDescricao;
            if (_cursor.isNull(_cursorIndexOfDescricao)) {
              _tmpDescricao = null;
            } else {
              _tmpDescricao = _cursor.getString(_cursorIndexOfDescricao);
            }
            final String _tmpTamanho;
            if (_cursor.isNull(_cursorIndexOfTamanho)) {
              _tmpTamanho = null;
            } else {
              _tmpTamanho = _cursor.getString(_cursorIndexOfTamanho);
            }
            final boolean _tmpDisponivel;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfDisponivel);
            _tmpDisponivel = _tmp != 0;
            final String _tmpImagemUrl;
            if (_cursor.isNull(_cursorIndexOfImagemUrl)) {
              _tmpImagemUrl = null;
            } else {
              _tmpImagemUrl = _cursor.getString(_cursorIndexOfImagemUrl);
            }
            _result = new Produto(_tmpId,_tmpNome,_tmpSabor,_tmpPreco,_tmpDescricao,_tmpTamanho,_tmpDisponivel,_tmpImagemUrl);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<Produto>> buscarDisponiveis() {
    final String _sql = "SELECT * FROM produtos WHERE disponivel = 1 ORDER BY nome ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"produtos"}, false, new Callable<List<Produto>>() {
      @Override
      @Nullable
      public List<Produto> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
          final int _cursorIndexOfSabor = CursorUtil.getColumnIndexOrThrow(_cursor, "sabor");
          final int _cursorIndexOfPreco = CursorUtil.getColumnIndexOrThrow(_cursor, "preco");
          final int _cursorIndexOfDescricao = CursorUtil.getColumnIndexOrThrow(_cursor, "descricao");
          final int _cursorIndexOfTamanho = CursorUtil.getColumnIndexOrThrow(_cursor, "tamanho");
          final int _cursorIndexOfDisponivel = CursorUtil.getColumnIndexOrThrow(_cursor, "disponivel");
          final int _cursorIndexOfImagemUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imagemUrl");
          final List<Produto> _result = new ArrayList<Produto>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Produto _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNome;
            if (_cursor.isNull(_cursorIndexOfNome)) {
              _tmpNome = null;
            } else {
              _tmpNome = _cursor.getString(_cursorIndexOfNome);
            }
            final String _tmpSabor;
            if (_cursor.isNull(_cursorIndexOfSabor)) {
              _tmpSabor = null;
            } else {
              _tmpSabor = _cursor.getString(_cursorIndexOfSabor);
            }
            final double _tmpPreco;
            _tmpPreco = _cursor.getDouble(_cursorIndexOfPreco);
            final String _tmpDescricao;
            if (_cursor.isNull(_cursorIndexOfDescricao)) {
              _tmpDescricao = null;
            } else {
              _tmpDescricao = _cursor.getString(_cursorIndexOfDescricao);
            }
            final String _tmpTamanho;
            if (_cursor.isNull(_cursorIndexOfTamanho)) {
              _tmpTamanho = null;
            } else {
              _tmpTamanho = _cursor.getString(_cursorIndexOfTamanho);
            }
            final boolean _tmpDisponivel;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfDisponivel);
            _tmpDisponivel = _tmp != 0;
            final String _tmpImagemUrl;
            if (_cursor.isNull(_cursorIndexOfImagemUrl)) {
              _tmpImagemUrl = null;
            } else {
              _tmpImagemUrl = _cursor.getString(_cursorIndexOfImagemUrl);
            }
            _item = new Produto(_tmpId,_tmpNome,_tmpSabor,_tmpPreco,_tmpDescricao,_tmpTamanho,_tmpDisponivel,_tmpImagemUrl);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Produto>> buscarTodos() {
    final String _sql = "SELECT * FROM produtos ORDER BY nome ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"produtos"}, false, new Callable<List<Produto>>() {
      @Override
      @Nullable
      public List<Produto> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
          final int _cursorIndexOfSabor = CursorUtil.getColumnIndexOrThrow(_cursor, "sabor");
          final int _cursorIndexOfPreco = CursorUtil.getColumnIndexOrThrow(_cursor, "preco");
          final int _cursorIndexOfDescricao = CursorUtil.getColumnIndexOrThrow(_cursor, "descricao");
          final int _cursorIndexOfTamanho = CursorUtil.getColumnIndexOrThrow(_cursor, "tamanho");
          final int _cursorIndexOfDisponivel = CursorUtil.getColumnIndexOrThrow(_cursor, "disponivel");
          final int _cursorIndexOfImagemUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imagemUrl");
          final List<Produto> _result = new ArrayList<Produto>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Produto _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNome;
            if (_cursor.isNull(_cursorIndexOfNome)) {
              _tmpNome = null;
            } else {
              _tmpNome = _cursor.getString(_cursorIndexOfNome);
            }
            final String _tmpSabor;
            if (_cursor.isNull(_cursorIndexOfSabor)) {
              _tmpSabor = null;
            } else {
              _tmpSabor = _cursor.getString(_cursorIndexOfSabor);
            }
            final double _tmpPreco;
            _tmpPreco = _cursor.getDouble(_cursorIndexOfPreco);
            final String _tmpDescricao;
            if (_cursor.isNull(_cursorIndexOfDescricao)) {
              _tmpDescricao = null;
            } else {
              _tmpDescricao = _cursor.getString(_cursorIndexOfDescricao);
            }
            final String _tmpTamanho;
            if (_cursor.isNull(_cursorIndexOfTamanho)) {
              _tmpTamanho = null;
            } else {
              _tmpTamanho = _cursor.getString(_cursorIndexOfTamanho);
            }
            final boolean _tmpDisponivel;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfDisponivel);
            _tmpDisponivel = _tmp != 0;
            final String _tmpImagemUrl;
            if (_cursor.isNull(_cursorIndexOfImagemUrl)) {
              _tmpImagemUrl = null;
            } else {
              _tmpImagemUrl = _cursor.getString(_cursorIndexOfImagemUrl);
            }
            _item = new Produto(_tmpId,_tmpNome,_tmpSabor,_tmpPreco,_tmpDescricao,_tmpTamanho,_tmpDisponivel,_tmpImagemUrl);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Produto>> buscarPorSabor(final String sabor) {
    final String _sql = "SELECT * FROM produtos WHERE sabor LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (sabor == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, sabor);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"produtos"}, false, new Callable<List<Produto>>() {
      @Override
      @Nullable
      public List<Produto> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
          final int _cursorIndexOfSabor = CursorUtil.getColumnIndexOrThrow(_cursor, "sabor");
          final int _cursorIndexOfPreco = CursorUtil.getColumnIndexOrThrow(_cursor, "preco");
          final int _cursorIndexOfDescricao = CursorUtil.getColumnIndexOrThrow(_cursor, "descricao");
          final int _cursorIndexOfTamanho = CursorUtil.getColumnIndexOrThrow(_cursor, "tamanho");
          final int _cursorIndexOfDisponivel = CursorUtil.getColumnIndexOrThrow(_cursor, "disponivel");
          final int _cursorIndexOfImagemUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imagemUrl");
          final List<Produto> _result = new ArrayList<Produto>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Produto _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNome;
            if (_cursor.isNull(_cursorIndexOfNome)) {
              _tmpNome = null;
            } else {
              _tmpNome = _cursor.getString(_cursorIndexOfNome);
            }
            final String _tmpSabor;
            if (_cursor.isNull(_cursorIndexOfSabor)) {
              _tmpSabor = null;
            } else {
              _tmpSabor = _cursor.getString(_cursorIndexOfSabor);
            }
            final double _tmpPreco;
            _tmpPreco = _cursor.getDouble(_cursorIndexOfPreco);
            final String _tmpDescricao;
            if (_cursor.isNull(_cursorIndexOfDescricao)) {
              _tmpDescricao = null;
            } else {
              _tmpDescricao = _cursor.getString(_cursorIndexOfDescricao);
            }
            final String _tmpTamanho;
            if (_cursor.isNull(_cursorIndexOfTamanho)) {
              _tmpTamanho = null;
            } else {
              _tmpTamanho = _cursor.getString(_cursorIndexOfTamanho);
            }
            final boolean _tmpDisponivel;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfDisponivel);
            _tmpDisponivel = _tmp != 0;
            final String _tmpImagemUrl;
            if (_cursor.isNull(_cursorIndexOfImagemUrl)) {
              _tmpImagemUrl = null;
            } else {
              _tmpImagemUrl = _cursor.getString(_cursorIndexOfImagemUrl);
            }
            _item = new Produto(_tmpId,_tmpNome,_tmpSabor,_tmpPreco,_tmpDescricao,_tmpTamanho,_tmpDisponivel,_tmpImagemUrl);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
