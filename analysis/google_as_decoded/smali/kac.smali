.class public final Lkac;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Ljava/lang/String;

.field public final d:Llab;

.field public e:Landroid/content/SharedPreferences;

.field public final f:Lpac;


# direct methods
.method public constructor <init>(Lkaa;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lkaa;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object v0, p0, Lkac;->a:Landroid/content/Context;

    .line 7
    .line 8
    iget-object v0, p1, Lkaa;->b:Ljava/util/concurrent/Executor;

    .line 9
    .line 10
    iput-object v0, p0, Lkac;->b:Ljava/util/concurrent/Executor;

    .line 11
    .line 12
    iget-object v0, p1, Lkaa;->c:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, Lkac;->c:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p1, Lkaa;->e:Lpac;

    .line 17
    .line 18
    iput-object v0, p0, Lkac;->f:Lpac;

    .line 19
    .line 20
    iget-object p1, p1, Lkaa;->d:Llab;

    .line 21
    .line 22
    iput-object p1, p0, Lkac;->d:Llab;

    .line 23
    .line 24
    return-void
    .line 25
.end method

.method public static a(Landroid/content/Context;Ljava/util/concurrent/Executor;)Lkaa;
    .locals 1

    .line 1
    new-instance v0, Lkaa;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0, p1}, Lkaa;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;)V

    .line 8
    .line 9
    .line 10
    return-object v0
    .line 11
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
