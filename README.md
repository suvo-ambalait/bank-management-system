# Bank Management System

Java আর MySQL দিয়ে বানানো একটা console ব্যাংকিং অ্যাপ। এখানে অ্যাকাউন্ট খোলা, টাকা জমা, টাকা তোলা, এক অ্যাকাউন্ট থেকে আরেক অ্যাকাউন্টে টাকা পাঠানো আর লেনদেনের ইতিহাস দেখা যাবে।

এই প্রজেক্টটা হাতে লিখে Java শেখার জন্য। প্রতিটা ফাইল নিজে টাইপ করতে হবে, কপি-পেস্ট করা যাবে না।

---

## কাজের অগ্রগতি

একটা ফাইল শেষ হলে `[ ]`-এর জায়গায় `[x]` লিখে দেবেন।

| # | ফাইল | কী শিখবেন | অবস্থা |
|---|---|---|---|
| 1 | `model/TransactionType.java` | `enum` | [x] |
| 2 | `exception/` ফোল্ডারের ৩টা ফাইল | custom exception, `extends`, `super` | [x] |
| 3 | `model/Account.java` | `abstract`, `private`, constructor, getter, `throws` | [x] |
| 4 | `model/SavingsAccount.java` | inheritance, `@Override`, `static final` | [ ] **এখন এটা** |
| 5 | `model/CurrentAccount.java` | polymorphism, method override | [ ] |
| 6 | `model/Transaction.java` | `LocalDateTime`, অবজেক্টের ভেতরে অবজেক্ট | [ ] |
| 7 | `util/InputValidator.java` | `static` মেথড | [ ] |
| 8 | `util/AccountNumberGenerator.java` | `static` ফিল্ড, নম্বর তৈরি | [ ] |
| 9 | `sql/schema.sql` | SQL টেবিল বানানো | [ ] |
| 10 | `db.properties` | কনফিগারেশন ফাইল | [ ] |
| 11 | `config/DatabaseConnection.java` | JDBC কানেকশন | [ ] |
| 12 | `repository/AccountRepository.java` | ডাটাবেসে save, find, update | [ ] |
| 13 | `repository/TransactionRepository.java` | ডাটাবেসে লেনদেন রাখা | [ ] |
| 14 | `service/BankService.java` | সব অংশ একসাথে জোড়া | [ ] |
| 15 | `Main.java` | `Scanner` দিয়ে মেনু | [ ] |

---

## এখন যা বাকি: `SavingsAccount.java`

- [x] `MINIMUM_BALANCE` constant
- [x] Constructor-এ ৫০০ টাকার কম হলে অ্যাকাউন্ট না খোলা
- [x] Constructor-এ নেগেটিভ সুদের হার আটকানো
- [x] `getInterestRate()` getter
- [x] `displayAccountDetails()` override
- [ ] `calculateInterest()`: কত সুদ হবে তার হিসাব
- [ ] `applyInterest()`: সুদের টাকা ব্যালেন্সে যোগ করা
- [ ] টাকা তোলার সময় ৫০০ টাকা রেখে দেওয়ার নিয়ম (এর জন্য `Account.java`-তেও একটা মেথড যোগ করতে হবে)
- [ ] ক্লাসের Javadoc-এর বানান ঠিক করা ("a on kind" হবে "a kind"), আর মেসেজে "openan" হবে "open an"
- [ ] `Main.java`-তে একটা savings account বানিয়ে টেস্ট করা

---

## প্রতিটা ফাইলের কাজ

### `model/`: ডেটার নকশা

প্রজেক্টের মূল জিনিসগুলো, যেমন অ্যাকাউন্ট আর লেনদেন, কেমন দেখতে আর কী কী নিয়ম মানে।

- **`TransactionType`**: লেনদেনের ধরন। মান শুধু তিনটা হতে পারে: `DEPOSIT`, `WITHDRAW`, `TRANSFER`।
- **`Account`**: সব অ্যাকাউন্টের সাধারণ অংশ, মানে নম্বর, নাম, ব্যালেন্স, জমা আর তোলা। এটা `abstract`, তাই সরাসরি `new Account(...)` বানানো যায় না।
- **`SavingsAccount`**: সুদ পাওয়া যায়, আর সবসময় কমপক্ষে ৫০০ টাকা রাখতে হয়।
- **`CurrentAccount`**: সুদ নেই, কিন্তু overdraft আছে, মানে ব্যালেন্সের চেয়ে কিছু বেশি টাকা তোলা যায়।
- **`Transaction`**: একটা লেনদেনের রেকর্ড। কোন অ্যাকাউন্ট, কত টাকা, কোন ধরন আর কখন হয়েছে।

### `exception/`: সমস্যার সংকেত

- **`InvalidAmountException`**: টাকার পরিমাণ শূন্য বা নেগেটিভ হলে।
- **`InsufficientBalanceException`**: যত টাকা তোলা যায় তার চেয়ে বেশি তুলতে চাইলে।
- **`AccountNotFoundException`**: দেওয়া অ্যাকাউন্ট নম্বর খুঁজে না পেলে।

### `util/`: সাহায্যকারী টুল

- **`InputValidator`**: ব্যবহারকারীর দেওয়া মান ঠিক আছে কিনা চেক করে, যেমন নাম খালি কিনা বা টাকার পরিমাণ সংখ্যা কিনা।
- **`AccountNumberGenerator`**: নতুন অ্যাকাউন্টের জন্য আলাদা নম্বর বানায়।

### `config/`: ডাটাবেসের সাথে যোগাযোগ

- **`DatabaseConnection`**: `db.properties` থেকে ঠিকানা আর পাসওয়ার্ড পড়ে MySQL-এর সাথে কানেক্ট করে।

### `repository/`: ডাটাবেসে পড়া আর লেখা

- **`AccountRepository`**: অ্যাকাউন্ট ডাটাবেসে সেভ করা, নম্বর দিয়ে খোঁজা আর ব্যালেন্স আপডেট করা।
- **`TransactionRepository`**: লেনদেন সেভ করা আর কোনো অ্যাকাউন্টের লেনদেনের ইতিহাস বের করা।

### `service/`: ব্যাংকের আসল কাজ

- **`BankService`**: সব অংশ এখানে একসাথে কাজ করে। যেমন transfer মানে এক অ্যাকাউন্ট থেকে টাকা কমানো, আরেকটায় যোগ করা, আর লেনদেনের রেকর্ড সেভ করা।

### `Main.java`: প্রোগ্রাম শুরু

- মেনু দেখায়, ব্যবহারকারীর ইনপুট নেয় আর `BankService`-কে কল করে।

### অন্য ফাইল

- **`sql/schema.sql`**: MySQL-এ টেবিল বানানোর SQL।
- **`db.properties`**: ডাটাবেসের URL, username আর password। এটা `.gitignore`-এ আছে, তাই git-এ যাবে না।
- **`lib/`**: MySQL connector jar এখানে রাখতে হবে। এটাও git-এ যাবে না, নিজে ডাউনলোড করতে হবে।

---

## যে নিয়মগুলো সবসময় মানতে হবে

1. **প্যাকেজ = ফোল্ডার।** প্রতিটা `.java` ফাইলের প্রথম লাইনে ফোল্ডার অনুযায়ী `package` লিখতে হবে। যেমন `src/com/bank/model/` ফোল্ডারের ফাইলে `package com.bank.model;`।
2. **ফিল্ড `private` রাখুন।** বাইরে থেকে পড়তে হলে getter দিন। বদলাতে দিতে চাইলে এমন মেথড দিন যেটা আগে নিয়ম চেক করে।
3. **ব্যালেন্স বদলানোর একমাত্র উপায় `deposit()` আর `withdraw()`।** `setBalance()` রাখা যাবে না।
4. **Documentation আর কোড মিলতে হবে।** Javadoc-এ যে নিয়মের কথা লিখবেন, কোডেও সেটা চেক করতে হবে।
5. **Javadoc ইংরেজিতে লিখুন, আর প্রথম বাক্যের শেষে `.` দিন।**
6. **কোনো সংখ্যা কোডের মাঝে সরাসরি না লিখে constant বানান।** যেমন `500`-এর বদলে `MINIMUM_BALANCE`।
7. **`super(...)` সবসময় constructor-এর প্রথম লাইনে লিখুন।**
8. **প্যারেন্টের মেথড override করলে উপরে `@Override` লিখুন।**

---

## Exception কোনটা কখন ব্যবহার করবেন

| অবস্থা | Exception | `throws` লিখতে হয়? |
|---|---|---|
| জমা বা তোলার সময় টাকার পরিমাণ ভুল | `InvalidAmountException` | হ্যাঁ |
| যথেষ্ট টাকা নেই | `InsufficientBalanceException` | হ্যাঁ |
| অ্যাকাউন্ট পাওয়া যায়নি | `AccountNotFoundException` | হ্যাঁ |
| অ্যাকাউন্ট খোলার সময় ভুল মান (খালি নাম, নেগেটিভ ব্যালেন্স ইত্যাদি) | `IllegalArgumentException` | না |

---

## কীভাবে চালাবেন

প্রজেক্টের মূল ফোল্ডার থেকে (`bank-management-system`):

**ডাটাবেস যোগ করার আগে:**

```bash
javac -d out src/com/bank/*.java src/com/bank/*/*.java
java -cp out com.bank.Main
```

**ডাটাবেস যোগ করার পরে** (`lib/`-এ jar রাখার পর):

```bash
javac -cp "lib/*" -d out src/com/bank/*.java src/com/bank/*/*.java
java -cp "out;lib/*" com.bank.Main
```

Windows-এ `out;lib/*`-এ `;` দিতে হয়। Mac বা Linux-এ দিতে হবে `:`।

যে ফাইলগুলো এখনো খালি সেগুলোতে শুধু `package` লাইনটা থাকলেও কম্পাইল হবে। একেবারে খালি ফাইল থাকলেও কোনো সমস্যা নেই।

`out/` ফোল্ডারে কম্পাইল করা `.class` ফাইল থাকে। এটা `.gitignore`-এ আছে।
