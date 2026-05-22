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
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nammapustaka.data.entity.Review;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Float;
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
public final class ReviewDao_Impl implements ReviewDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Review> __insertionAdapterOfReview;

  private final EntityDeletionOrUpdateAdapter<Review> __deletionAdapterOfReview;

  public ReviewDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfReview = new EntityInsertionAdapter<Review>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `reviews` (`id`,`bookId`,`studentId`,`rating`,`reviewText`,`reviewDate`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Review entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getBookId());
        statement.bindLong(3, entity.getStudentId());
        statement.bindDouble(4, entity.getRating());
        if (entity.getReviewText() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getReviewText());
        }
        statement.bindLong(6, entity.getReviewDate());
      }
    };
    this.__deletionAdapterOfReview = new EntityDeletionOrUpdateAdapter<Review>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `reviews` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Review entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insertReview(final Review review, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfReview.insertAndReturnId(review);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteReview(final Review review, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfReview.handle(review);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<ReviewWithDetails>> getAllReviewsWithDetails() {
    final String _sql = "\n"
            + "        SELECT r.id as reviewId, r.bookId, b.title as bookTitle,\n"
            + "               r.studentId, s.name as studentName,\n"
            + "               r.rating, r.reviewText, r.reviewDate\n"
            + "        FROM reviews r\n"
            + "        JOIN books b ON r.bookId = b.id\n"
            + "        JOIN students s ON r.studentId = s.id\n"
            + "        ORDER BY r.reviewDate DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reviews", "books",
        "students"}, false, new Callable<List<ReviewWithDetails>>() {
      @Override
      @Nullable
      public List<ReviewWithDetails> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfReviewId = 0;
          final int _cursorIndexOfBookId = 1;
          final int _cursorIndexOfBookTitle = 2;
          final int _cursorIndexOfStudentId = 3;
          final int _cursorIndexOfStudentName = 4;
          final int _cursorIndexOfRating = 5;
          final int _cursorIndexOfReviewText = 6;
          final int _cursorIndexOfReviewDate = 7;
          final List<ReviewWithDetails> _result = new ArrayList<ReviewWithDetails>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReviewWithDetails _item;
            final long _tmpReviewId;
            _tmpReviewId = _cursor.getLong(_cursorIndexOfReviewId);
            final long _tmpBookId;
            _tmpBookId = _cursor.getLong(_cursorIndexOfBookId);
            final String _tmpBookTitle;
            if (_cursor.isNull(_cursorIndexOfBookTitle)) {
              _tmpBookTitle = null;
            } else {
              _tmpBookTitle = _cursor.getString(_cursorIndexOfBookTitle);
            }
            final long _tmpStudentId;
            _tmpStudentId = _cursor.getLong(_cursorIndexOfStudentId);
            final String _tmpStudentName;
            if (_cursor.isNull(_cursorIndexOfStudentName)) {
              _tmpStudentName = null;
            } else {
              _tmpStudentName = _cursor.getString(_cursorIndexOfStudentName);
            }
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpReviewText;
            if (_cursor.isNull(_cursorIndexOfReviewText)) {
              _tmpReviewText = null;
            } else {
              _tmpReviewText = _cursor.getString(_cursorIndexOfReviewText);
            }
            final long _tmpReviewDate;
            _tmpReviewDate = _cursor.getLong(_cursorIndexOfReviewDate);
            _item = new ReviewWithDetails(_tmpReviewId,_tmpBookId,_tmpBookTitle,_tmpStudentId,_tmpStudentName,_tmpRating,_tmpReviewText,_tmpReviewDate);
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
  public LiveData<List<ReviewWithDetails>> getReviewsForBook(final long bookId) {
    final String _sql = "\n"
            + "        SELECT r.id as reviewId, r.bookId, b.title as bookTitle,\n"
            + "               r.studentId, s.name as studentName,\n"
            + "               r.rating, r.reviewText, r.reviewDate\n"
            + "        FROM reviews r\n"
            + "        JOIN books b ON r.bookId = b.id\n"
            + "        JOIN students s ON r.studentId = s.id\n"
            + "        WHERE r.bookId = ?\n"
            + "        ORDER BY r.reviewDate DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bookId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reviews", "books",
        "students"}, false, new Callable<List<ReviewWithDetails>>() {
      @Override
      @Nullable
      public List<ReviewWithDetails> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfReviewId = 0;
          final int _cursorIndexOfBookId = 1;
          final int _cursorIndexOfBookTitle = 2;
          final int _cursorIndexOfStudentId = 3;
          final int _cursorIndexOfStudentName = 4;
          final int _cursorIndexOfRating = 5;
          final int _cursorIndexOfReviewText = 6;
          final int _cursorIndexOfReviewDate = 7;
          final List<ReviewWithDetails> _result = new ArrayList<ReviewWithDetails>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReviewWithDetails _item;
            final long _tmpReviewId;
            _tmpReviewId = _cursor.getLong(_cursorIndexOfReviewId);
            final long _tmpBookId;
            _tmpBookId = _cursor.getLong(_cursorIndexOfBookId);
            final String _tmpBookTitle;
            if (_cursor.isNull(_cursorIndexOfBookTitle)) {
              _tmpBookTitle = null;
            } else {
              _tmpBookTitle = _cursor.getString(_cursorIndexOfBookTitle);
            }
            final long _tmpStudentId;
            _tmpStudentId = _cursor.getLong(_cursorIndexOfStudentId);
            final String _tmpStudentName;
            if (_cursor.isNull(_cursorIndexOfStudentName)) {
              _tmpStudentName = null;
            } else {
              _tmpStudentName = _cursor.getString(_cursorIndexOfStudentName);
            }
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpReviewText;
            if (_cursor.isNull(_cursorIndexOfReviewText)) {
              _tmpReviewText = null;
            } else {
              _tmpReviewText = _cursor.getString(_cursorIndexOfReviewText);
            }
            final long _tmpReviewDate;
            _tmpReviewDate = _cursor.getLong(_cursorIndexOfReviewDate);
            _item = new ReviewWithDetails(_tmpReviewId,_tmpBookId,_tmpBookTitle,_tmpStudentId,_tmpStudentName,_tmpRating,_tmpReviewText,_tmpReviewDate);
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
  public Object getAverageRating(final long bookId, final Continuation<? super Float> $completion) {
    final String _sql = "SELECT AVG(rating) FROM reviews WHERE bookId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bookId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Float>() {
      @Override
      @Nullable
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final Float _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getFloat(0);
            }
            _result = _tmp;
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
