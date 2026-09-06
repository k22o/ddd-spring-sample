# ddd-sample

## ドメイン駆動設計とは

- ソフトウェアを「業務のルール（ドメイン）」を中心に設計する考え方
- ドメインとはそのシステムが解決したい業務領域
- ドメインを適切にモデリングしていくことで、セキュアな処理を多層に積み重ねた、安全な実装にすることができる
  - cf. セキュアバイデザイン

## DDDにおける構成要素

- Application:
    - application service: ドメインの処理を行う
- Domain: 「知識」を表す
    - Entity: 同じものかどうかを識別子で判断する、値の変更を許容する (mutable)
    - Value Object: 値が同じかどうかで同一性が決まる、immutableである必要がある
    - Domain Service: ドメインを操作するもの。valueやentity内に含めるのがおかしい場合に作成
    - aggregate: 関連するオブジェクト群を 1 つのユニットとして管理する
    - factory: ドメインを生成するための役割をもったもの。ドメインの生成が複雑な場合に利用する。
    - specification: オブジェクトの評価を行うオブジェクト。serviceなどに書くと流れがわからなくなる場合に利用。
- InfraStructure:
    - repository: データに関する処理を行う
    - O/R mapper: データベースとobjectの相互マッピング


## DDD を実現するためのアーキテクチャ


### Layered Architecture

データの処理体系を以下の4層に分割し、依存関係が上から下になるようにする。

- Presentation: 入出力。viewやcontroller、表示のためのHelperなど。
- Application: ドメインを利用して実際の処理を駆動する。
- Domain: ドメイン
- InfraStructure: データベースへのアクセス、メッセージ送信など


### Clean Architecture

ベーシックなLayered ArchitectureにDIP (c.f. SOLID原則) を適用すれば、以下の依存関係になる。
こんなイメージ -> https://terasolunaorg.github.io/guideline/current/ja/Overview/ApplicationLayering.html

依存関係を逆転させる上で、IntraStructureのインターフェースが、Domainに設定されることになる。
すなわち、  
domain -> Infrastructure  
だったものが、  
domain -> repository (in Domain) <- repositoryImpl (in Infrastructure)  
となる。

## DDDのレポジトリ構成の例

```
java/
├── presentation/
│   ├── controller/
│   ├── request/
│   ├── response/
│   └── exception/
│
├── application/
│   ├── usecase/ 
│   └── dto/ # domainをpresentationに渡すためにdtoを利用
│
├── domain/
│   ├── model/ (entity,valueobject,aggregate,event)
│   ├── repository/ # interface
│   ├── client/ # interface
│   ├── exception/ # ドメインに関わるexception
│   ├── service/ # domain service
│   ├── factory/
│   └── specification/
│
├── infrastructure/
│   ├── db/ #database用    
│   │   ├── record/ #entityでもいいが、domainと紛らわしいため
│   │   ├── repository/ # repositoryImpl
│   │   ├── mapper/ # Mybatis想定でmapper
│   │   └── dao/ # mapperをラップする場合などに使う
│   └── client/ #APIリクエスト用    
│       ├── dto/ 
│       └── clientImpl
│
└── config/ # 設定クラス（DDDのレイヤーに属さない横断的な設定）
```

※ データの詰め替え

- infra層で record/dto <-> domain
- Application層で domain <-> dto
- Presentation層で dto -> Response, request -> dto

## ドメイン実装のポイント

-　Javaの場合、Entity: class, Value Object: Recordにするのが自然
- design by contract (契約による設計) を念頭に実装する
   - contractは、「事前条件」と「事後条件」からなり、これらを満たすようにする
   - 事前条件: 与える入力が満たすべき条件
     - メソッドの最初でチェックし、問題があればexceptionやデフォルト値を返す (fail-first)
   - 事後条件: 処理した結果が満たすべき条件
- 空のコンストラクタの利用はできるだけ避ける
   - ドメインが持つべき制約を設計に盛り込めていないと道義なため
- クラスの外から変更できるような実装 (set可能なオブジェクトを渡す、Listの参照渡しなど) をしない
- 例外処理を書く場合は、自前のクラスを実装する
  - 通常の例外を使うと「技術的例外」なのか「ビジネス例外」なのかがわからないたいめ
  - あるいは、「ビジネス観点の例外を例外にせず、失敗を想定したもの」として実装する