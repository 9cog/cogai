.class public final Lmdg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmep;


# static fields
.field private static final c:Lmgb;


# instance fields
.field private final a:Llai;

.field private final b:Lmgb;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lmdn;->a:Lmgb;

    .line 2
    .line 3
    sput-object v0, Lmdg;->c:Lmgb;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Llai;Lmgb;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lmdg;->a:Llai;

    .line 8
    .line 9
    iput-object p2, p0, Lmdg;->b:Lmgb;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final bridge synthetic a()Lmeq;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lmdg;->b()Lmdf;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Lmdf;
    .locals 2

    .line 1
    new-instance v0, Lmdf;

    .line 2
    .line 3
    invoke-direct {v0}, Lmdf;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lmdg;->a:Llai;

    .line 7
    .line 8
    iput-object v1, v0, Lmdq;->a:Llai;

    .line 9
    .line 10
    iget-object p0, p0, Lmdg;->b:Lmgb;

    .line 11
    .line 12
    iput-object p0, v0, Lmdq;->b:Lmgb;

    .line 13
    .line 14
    return-object v0
    .line 15
    .line 16
    .line 17
    .line 18
.end method
