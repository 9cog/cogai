.class public final Lidz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lned;


# instance fields
.field private final a:Lobt;

.field private final b:Lobt;


# direct methods
.method public constructor <init>(Lobt;Lobt;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lidz;->a:Lobt;

    .line 5
    .line 6
    iput-object p2, p0, Lidz;->b:Lobt;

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
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lidz;->a:Lobt;

    .line 2
    .line 3
    check-cast v0, Licp;

    .line 4
    .line 5
    invoke-virtual {v0}, Licp;->b()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Lidz;->b:Lobt;

    .line 10
    .line 11
    invoke-interface {p0}, Lobt;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lkzi;

    .line 16
    .line 17
    sget-object v1, Ljxl;->a:Ljava/util/regex/Pattern;

    .line 18
    .line 19
    new-instance v1, Ljxk;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Ljxk;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    const-string v0, "mdd_pds_config"

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljxk;->c(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "DiagSharedFiles"

    .line 30
    .line 31
    invoke-static {v0, p0}, Lhie;->e(Ljava/lang/String;Lkzi;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v1, p0}, Ljxk;->d(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljxk;->a()Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Logl;->V(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-object p0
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
.end method
