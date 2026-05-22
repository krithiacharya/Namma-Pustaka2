# 📚 Namma Pustaka — Smart Library Assistant

**MindMatrix VTU Internship Program | Project #97**
Android App using GenAI — Education Domain

---

## 🏫 About the App

Namma Pustaka turns a school's bookshelf into a digital smart library. Teachers can track
which students have which books, get overdue alerts, and students can browse, borrow, and
review books — all from a simple Android app.

---

## 📂 Project Structure

```
app/src/main/java/com/nammapustaka/
├── data/
│   ├── entity/         → Book, Student, Transaction, Review (Room Entities)
│   ├── dao/            → BookDao, StudentDao, TransactionDao, ReviewDao
│   └── AppDatabase.kt  → Room Database singleton
├── repository/         → BookRepository, StudentRepository, TransactionRepository, ReviewRepository
├── viewmodel/          → BookViewModel, StudentViewModel, TransactionViewModel, ReviewViewModel
├── ui/
│   ├── MainActivity.kt           → Bottom Navigation host
│   ├── catalog/                  → BookCatalogFragment + BookAdapter + BookDetailActivity
│   ├── borrow/                   → BorrowFragment + QRBorrowActivity + QRGenerateActivity
│   ├── review/                   → ReviewFragment + ReviewAdapter
│   ├── leaderboard/              → LeaderboardFragment + LeaderboardAdapter
│   ├── addbook/                  → AddBookActivity (camera + gallery cover)
│   └── students/                 → StudentActivity + StudentAdapter
└── NammaPustakaApp.kt            → Application class (DI via lazy properties)
```

---

## 🚀 How to Open in Android Studio

1. **Unzip** this folder anywhere on your computer.
2. Open **Android Studio** → `File` → `Open` → select the `NammaPustaka` folder.
3. Wait for **Gradle sync** to complete (it downloads dependencies automatically).
4. Connect an Android device (API 24+) or start an emulator.
5. Click ▶ **Run**.

> ⚠️ If Gradle sync fails, go to `File → Invalidate Caches / Restart`.

---

## ✅ Success Criteria — All Implemented

| Criterion | Where |
|-----------|-------|
| Add book via camera | `AddBookActivity` — Camera + Gallery buttons |
| Overdue text turns RED | `TransactionAdapter.kt` — line sets `Color.RED` on due date |
| Search by Book Name / Author | `BookCatalogFragment` — live search via `MediatorLiveData` |
| QR scan to issue book | `QRBorrowActivity` — ML Kit barcode scanner |
| Category filter (Story, Science, History…) | `BookCatalogFragment` — chip group |
| Reading Leaderboard | `LeaderboardFragment` — sorted by pages read |
| Star ratings + one-line review | `BookDetailActivity` — ReviewSection |
| Room DB persistence | `AppDatabase.kt` — all 4 entities |

---

## 🔑 Key Features & Flows

### 📖 Book Catalog
- Grid layout (2 columns) showing cover photo, title, author, category
- Filter chips: All / Story / Science / History / Kannada / Mathematics / Other
- Live search by title or author
- Green "Available" / Orange "Issued" badges

### 📷 Add New Book
- Take a photo of the book cover with the device camera
- OR pick from gallery
- Fill in title, author, category, pages, description
- QR code is **auto-generated** (UUID-based) on save

### 🔲 QR Borrow (Issue a Book)
- Opens camera with ML Kit live QR scanner
- Scans the QR sticker on the book
- Select student from dropdown
- Tap "Issue Book" — book marked unavailable, transaction recorded

### ⚠️ Overdue Detection
- Due date = Issue date + 14 days (configurable in `Transaction.kt`)
- `TransactionAdapter` compares `System.currentTimeMillis() > dueDate`
- Due date text turns **RED**, "OVERDUE" badge appears, card background turns pink
- Badge counter on bottom nav tab shows overdue count

### 🏆 Leaderboard
- Sorted by `totalPagesRead` DESC
- Pages are added automatically when a book is returned (based on book's page count)
- Gold/Silver/Bronze highlight for top 3

### ⭐ Review Corner
- Students leave a star rating (0.5 step) + one-sentence review per book
- Accessible from Book Detail screen
- All reviews visible in the Reviews tab

---

## 🗄️ Database Schema

```
books           → id, title, author, category, coverImagePath, totalPages, qrCode, isAvailable
students        → id, name, className, rollNumber, totalPagesRead, booksRead
transactions    → id, bookId, studentId, issueDate, dueDate, returnDate, isReturned
reviews         → id, bookId, studentId, rating, reviewText, reviewDate
```

---

## 🛠️ Tech Stack

| Component | Library |
|-----------|---------|
| Language | Kotlin |
| Database | Room (SQLite) |
| Architecture | MVVM + Repository |
| UI | ViewBinding, Material Components |
| Navigation | Jetpack Navigation Component |
| Camera | CameraX |
| QR Scanning | ML Kit Barcode Scanning |
| QR Generation | ZXing (journeyapps) |
| Image Loading | Glide |
| Async | Kotlin Coroutines + LiveData |

---

## 📱 Minimum Requirements

- Android 7.0 (API 24) or higher
- Camera (for QR scan and cover photo — optional if only gallery used)
- ~50 MB storage

---

## 🔧 Extending the App

- **Notifications for overdue**: Use `WorkManager` to schedule daily checks
- **Kannada summaries**: Integrate Gemini API with a Kannada prompt
- **Export report**: Add CSV export of transaction history
- **Multi-library support**: Add a `libraryId` field to entities

---

*Built for MindMatrix VTU Internship Program — Project 97*
