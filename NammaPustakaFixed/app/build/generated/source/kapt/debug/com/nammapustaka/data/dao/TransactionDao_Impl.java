package com.nammapustaka.data.dao;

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
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nammapustaka.data.entity.Transaction;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class TransactionDao_Impl implements TransactionDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Transaction> __insertionAdapterOfTransaction;

  private final EntityDeletionOrUpdateAdapter<Transaction> __updateAdapterOfTransaction;

  private final SharedSQLiteStatement __preparedStmtOfMarkAsReturned;

  public TransactionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTransaction = new EntityInsertionAdapter<Transaction>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `transactions` (`id`,`bookId`,`studentId`,`issueDate`,`dueDate`,`returnDate`,`isReturned`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Transaction entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getBookId());
        statement.bindLong(3, entity.getStudentId());
        statement.bindLong(4, entity.getIssueDate());
        statement.bindLong(5, entity.getDueDate());
        if (entity.getReturnDate() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getReturnDate());
        }
        final int _tmp = entity.isReturned() ? 1 : 0;
        statement.bindLong(7, _tmp);
      }
    };
    this.__updateAdapterOfTransaction = new EntityDeletionOrUpdateAdapter<Transaction>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `transactions` SET `id` = ?,`bookId` = ?,`studentId` = ?,`issueDate` = ?,`dueDate` = ?,`returnDate` = ?,`isReturned` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Transaction entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getBookId());
        statement.bindLong(3, entity.getStudentId());
        statement.bindLong(4, entity.getIssueDate());
        statement.bindLong(5, entity.getDueDate());
        if (entity.getReturnDate() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getReturnDate());
        }
        final int _tmp = entity.isReturned() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getId());
      }
    };
    this.__preparedStmtOfMarkAsReturned = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE transactions SET isReturned = 1, returnDate = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertTransaction(final Transaction transaction,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTransaction.insertAndReturnId(transaction);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTransaction(final Transaction transaction,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTransaction.handle(transaction);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markAsReturned(final long transactionId, final long returnDate,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAsReturned.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, returnDate);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, transactionId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfMarkAsReturned.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<TransactionWithDetails>> getAllTransactionsWithDetails() {
    final String _sql = "\n"
            + "        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,\n"
            + "               t.studentId, s.name as studentName, s.className,\n"
            + "               t.issueDate, t.dueDate, t.returnDate, t.isReturned\n"
            + "        FROM transactions t\n"
            + "        JOIN books b ON t.bookId = b.id\n"
            + "        JOIN students s ON t.studentId = s.id\n"
            + "        ORDER BY t.issueDate DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions", "books",
        "students"}, false, new Callable<List<TransactionWithDetails>>() {
      @Override
      @Nullable
      public List<TransactionWithDetails> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfTransactionId = 0;
          final int _cursorIndexOfBookId = 1;
          final int _cursorIndexOfBookTitle = 2;
          final int _cursorIndexOfBookAuthor = 3;
          final int _cursorIndexOfStudentId = 4;
          final int _cursorIndexOfStudentName = 5;
          final int _cursorIndexOfClassName = 6;
          final int _cursorIndexOfIssueDate = 7;
          final int _cursorIndexOfDueDate = 8;
          final int _cursorIndexOfReturnDate = 9;
          final int _cursorIndexOfIsReturned = 10;
          final List<TransactionWithDetails> _result = new ArrayList<TransactionWithDetails>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TransactionWithDetails _item;
            final long _tmpTransactionId;
            _tmpTransactionId = _cursor.getLong(_cursorIndexOfTransactionId);
            final long _tmpBookId;
            _tmpBookId = _cursor.getLong(_cursorIndexOfBookId);
            final String _tmpBookTitle;
            if (_cursor.isNull(_cursorIndexOfBookTitle)) {
              _tmpBookTitle = null;
            } else {
              _tmpBookTitle = _cursor.getString(_cursorIndexOfBookTitle);
            }
            final String _tmpBookAuthor;
            if (_cursor.isNull(_cursorIndexOfBookAuthor)) {
              _tmpBookAuthor = null;
            } else {
              _tmpBookAuthor = _cursor.getString(_cursorIndexOfBookAuthor);
            }
            final long _tmpStudentId;
            _tmpStudentId = _cursor.getLong(_cursorIndexOfStudentId);
            final String _tmpStudentName;
            if (_cursor.isNull(_cursorIndexOfStudentName)) {
              _tmpStudentName = null;
            } else {
              _tmpStudentName = _cursor.getString(_cursorIndexOfStudentName);
            }
            final String _tmpClassName;
            if (_cursor.isNull(_cursorIndexOfClassName)) {
              _tmpClassName = null;
            } else {
              _tmpClassName = _cursor.getString(_cursorIndexOfClassName);
            }
            final long _tmpIssueDate;
            _tmpIssueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpReturnDate;
            if (_cursor.isNull(_cursorIndexOfReturnDate)) {
              _tmpReturnDate = null;
            } else {
              _tmpReturnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            }
            final boolean _tmpIsReturned;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsReturned);
            _tmpIsReturned = _tmp != 0;
            _item = new TransactionWithDetails(_tmpTransactionId,_tmpBookId,_tmpBookTitle,_tmpBookAuthor,_tmpStudentId,_tmpStudentName,_tmpClassName,_tmpIssueDate,_tmpDueDate,_tmpReturnDate,_tmpIsReturned);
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
  public LiveData<List<TransactionWithDetails>> getActiveTransactionsWithDetails() {
    final String _sql = "\n"
            + "        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,\n"
            + "               t.studentId, s.name as studentName, s.className,\n"
            + "               t.issueDate, t.dueDate, t.returnDate, t.isReturned\n"
            + "        FROM transactions t\n"
            + "        JOIN books b ON t.bookId = b.id\n"
            + "        JOIN students s ON t.studentId = s.id\n"
            + "        WHERE t.isReturned = 0\n"
            + "        ORDER BY t.dueDate ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions", "books",
        "students"}, false, new Callable<List<TransactionWithDetails>>() {
      @Override
      @Nullable
      public List<TransactionWithDetails> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfTransactionId = 0;
          final int _cursorIndexOfBookId = 1;
          final int _cursorIndexOfBookTitle = 2;
          final int _cursorIndexOfBookAuthor = 3;
          final int _cursorIndexOfStudentId = 4;
          final int _cursorIndexOfStudentName = 5;
          final int _cursorIndexOfClassName = 6;
          final int _cursorIndexOfIssueDate = 7;
          final int _cursorIndexOfDueDate = 8;
          final int _cursorIndexOfReturnDate = 9;
          final int _cursorIndexOfIsReturned = 10;
          final List<TransactionWithDetails> _result = new ArrayList<TransactionWithDetails>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TransactionWithDetails _item;
            final long _tmpTransactionId;
            _tmpTransactionId = _cursor.getLong(_cursorIndexOfTransactionId);
            final long _tmpBookId;
            _tmpBookId = _cursor.getLong(_cursorIndexOfBookId);
            final String _tmpBookTitle;
            if (_cursor.isNull(_cursorIndexOfBookTitle)) {
              _tmpBookTitle = null;
            } else {
              _tmpBookTitle = _cursor.getString(_cursorIndexOfBookTitle);
            }
            final String _tmpBookAuthor;
            if (_cursor.isNull(_cursorIndexOfBookAuthor)) {
              _tmpBookAuthor = null;
            } else {
              _tmpBookAuthor = _cursor.getString(_cursorIndexOfBookAuthor);
            }
            final long _tmpStudentId;
            _tmpStudentId = _cursor.getLong(_cursorIndexOfStudentId);
            final String _tmpStudentName;
            if (_cursor.isNull(_cursorIndexOfStudentName)) {
              _tmpStudentName = null;
            } else {
              _tmpStudentName = _cursor.getString(_cursorIndexOfStudentName);
            }
            final String _tmpClassName;
            if (_cursor.isNull(_cursorIndexOfClassName)) {
              _tmpClassName = null;
            } else {
              _tmpClassName = _cursor.getString(_cursorIndexOfClassName);
            }
            final long _tmpIssueDate;
            _tmpIssueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpReturnDate;
            if (_cursor.isNull(_cursorIndexOfReturnDate)) {
              _tmpReturnDate = null;
            } else {
              _tmpReturnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            }
            final boolean _tmpIsReturned;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsReturned);
            _tmpIsReturned = _tmp != 0;
            _item = new TransactionWithDetails(_tmpTransactionId,_tmpBookId,_tmpBookTitle,_tmpBookAuthor,_tmpStudentId,_tmpStudentName,_tmpClassName,_tmpIssueDate,_tmpDueDate,_tmpReturnDate,_tmpIsReturned);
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
  public LiveData<List<TransactionWithDetails>> getOverdueTransactions(final long currentTime) {
    final String _sql = "\n"
            + "        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,\n"
            + "               t.studentId, s.name as studentName, s.className,\n"
            + "               t.issueDate, t.dueDate, t.returnDate, t.isReturned\n"
            + "        FROM transactions t\n"
            + "        JOIN books b ON t.bookId = b.id\n"
            + "        JOIN students s ON t.studentId = s.id\n"
            + "        WHERE t.isReturned = 0 AND t.dueDate < ?\n"
            + "        ORDER BY t.dueDate ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions", "books",
        "students"}, false, new Callable<List<TransactionWithDetails>>() {
      @Override
      @Nullable
      public List<TransactionWithDetails> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfTransactionId = 0;
          final int _cursorIndexOfBookId = 1;
          final int _cursorIndexOfBookTitle = 2;
          final int _cursorIndexOfBookAuthor = 3;
          final int _cursorIndexOfStudentId = 4;
          final int _cursorIndexOfStudentName = 5;
          final int _cursorIndexOfClassName = 6;
          final int _cursorIndexOfIssueDate = 7;
          final int _cursorIndexOfDueDate = 8;
          final int _cursorIndexOfReturnDate = 9;
          final int _cursorIndexOfIsReturned = 10;
          final List<TransactionWithDetails> _result = new ArrayList<TransactionWithDetails>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TransactionWithDetails _item;
            final long _tmpTransactionId;
            _tmpTransactionId = _cursor.getLong(_cursorIndexOfTransactionId);
            final long _tmpBookId;
            _tmpBookId = _cursor.getLong(_cursorIndexOfBookId);
            final String _tmpBookTitle;
            if (_cursor.isNull(_cursorIndexOfBookTitle)) {
              _tmpBookTitle = null;
            } else {
              _tmpBookTitle = _cursor.getString(_cursorIndexOfBookTitle);
            }
            final String _tmpBookAuthor;
            if (_cursor.isNull(_cursorIndexOfBookAuthor)) {
              _tmpBookAuthor = null;
            } else {
              _tmpBookAuthor = _cursor.getString(_cursorIndexOfBookAuthor);
            }
            final long _tmpStudentId;
            _tmpStudentId = _cursor.getLong(_cursorIndexOfStudentId);
            final String _tmpStudentName;
            if (_cursor.isNull(_cursorIndexOfStudentName)) {
              _tmpStudentName = null;
            } else {
              _tmpStudentName = _cursor.getString(_cursorIndexOfStudentName);
            }
            final String _tmpClassName;
            if (_cursor.isNull(_cursorIndexOfClassName)) {
              _tmpClassName = null;
            } else {
              _tmpClassName = _cursor.getString(_cursorIndexOfClassName);
            }
            final long _tmpIssueDate;
            _tmpIssueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpReturnDate;
            if (_cursor.isNull(_cursorIndexOfReturnDate)) {
              _tmpReturnDate = null;
            } else {
              _tmpReturnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            }
            final boolean _tmpIsReturned;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsReturned);
            _tmpIsReturned = _tmp != 0;
            _item = new TransactionWithDetails(_tmpTransactionId,_tmpBookId,_tmpBookTitle,_tmpBookAuthor,_tmpStudentId,_tmpStudentName,_tmpClassName,_tmpIssueDate,_tmpDueDate,_tmpReturnDate,_tmpIsReturned);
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
  public LiveData<List<Transaction>> getTransactionsByStudent(final long studentId) {
    final String _sql = "SELECT * FROM transactions WHERE studentId = ? ORDER BY issueDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, studentId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions"}, false, new Callable<List<Transaction>>() {
      @Override
      @Nullable
      public List<Transaction> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookId");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "studentId");
          final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issueDate");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
          final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "returnDate");
          final int _cursorIndexOfIsReturned = CursorUtil.getColumnIndexOrThrow(_cursor, "isReturned");
          final List<Transaction> _result = new ArrayList<Transaction>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Transaction _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpBookId;
            _tmpBookId = _cursor.getLong(_cursorIndexOfBookId);
            final long _tmpStudentId;
            _tmpStudentId = _cursor.getLong(_cursorIndexOfStudentId);
            final long _tmpIssueDate;
            _tmpIssueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpReturnDate;
            if (_cursor.isNull(_cursorIndexOfReturnDate)) {
              _tmpReturnDate = null;
            } else {
              _tmpReturnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            }
            final boolean _tmpIsReturned;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsReturned);
            _tmpIsReturned = _tmp != 0;
            _item = new Transaction(_tmpId,_tmpBookId,_tmpStudentId,_tmpIssueDate,_tmpDueDate,_tmpReturnDate,_tmpIsReturned);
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
  public Object getActiveTransactionForBook(final long bookId,
      final Continuation<? super Transaction> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE bookId = ? AND isReturned = 0 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bookId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Transaction>() {
      @Override
      @Nullable
      public Transaction call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookId");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "studentId");
          final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issueDate");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
          final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "returnDate");
          final int _cursorIndexOfIsReturned = CursorUtil.getColumnIndexOrThrow(_cursor, "isReturned");
          final Transaction _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpBookId;
            _tmpBookId = _cursor.getLong(_cursorIndexOfBookId);
            final long _tmpStudentId;
            _tmpStudentId = _cursor.getLong(_cursorIndexOfStudentId);
            final long _tmpIssueDate;
            _tmpIssueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpReturnDate;
            if (_cursor.isNull(_cursorIndexOfReturnDate)) {
              _tmpReturnDate = null;
            } else {
              _tmpReturnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            }
            final boolean _tmpIsReturned;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsReturned);
            _tmpIsReturned = _tmp != 0;
            _result = new Transaction(_tmpId,_tmpBookId,_tmpStudentId,_tmpIssueDate,_tmpDueDate,_tmpReturnDate,_tmpIsReturned);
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
  public LiveData<Integer> getOverdueCount(final long currentTime) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE isReturned = 0 AND dueDate < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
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
