.class public final synthetic Ljzt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljzx;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljzx;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljzt;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljzt;->a:Ljzx;

    .line 7
    .line 8
    return-void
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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 2

    .line 1
    iget v0, p0, Ljzt;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ljzt;->a:Ljzx;

    .line 6
    .line 7
    iget-object v0, p0, Ljzx;->e:Lkvd;

    .line 8
    .line 9
    invoke-virtual {v0}, Lkvd;->c()Lman;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;

    .line 18
    .line 19
    iget-object v1, p0, Ljzx;->a:Lman;

    .line 20
    .line 21
    invoke-static {v1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroid/net/Uri;

    .line 26
    .line 27
    invoke-virtual {p0, v1, p1, v0}, Ljzx;->f(Landroid/net/Uri;Ljava/lang/Object;Lcom/google/android/libraries/storage/protostore/MappedCounterCacheVersion;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lmai;->a:Lman;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    check-cast p1, Landroid/net/Uri;

    .line 34
    .line 35
    iget-object p0, p0, Ljzt;->a:Ljzx;

    .line 36
    .line 37
    iget-object p0, p0, Ljzx;->e:Lkvd;

    .line 38
    .line 39
    invoke-virtual {p0}, Lkvd;->c()Lman;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
