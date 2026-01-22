.class public final synthetic Lnkr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnxb;


# instance fields
.field public final synthetic a:Lnks;

.field public final synthetic b:Lnkt;


# direct methods
.method public synthetic constructor <init>(Lnks;Lnkt;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lnkr;->a:Lnks;

    .line 5
    .line 6
    iput-object p2, p0, Lnkr;->b:Lnkt;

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
.method public final a(Ljava/util/List;)Lnrs;
    .locals 1

    .line 1
    iget-object v0, p0, Lnkr;->a:Lnks;

    .line 2
    .line 3
    iget-object v0, v0, Lnks;->b:Lnlg;

    .line 4
    .line 5
    iput-object p1, v0, Lnlg;->a:Ljava/util/List;

    .line 6
    .line 7
    new-instance p1, Lnli;

    .line 8
    .line 9
    invoke-direct {p1, v0}, Lnli;-><init>(Lnlg;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, Lnli;->b:Lnme;

    .line 13
    .line 14
    iget-object p0, p0, Lnkr;->b:Lnkt;

    .line 15
    .line 16
    iput-object v0, p0, Lnkt;->a:Landroid/os/IBinder;

    .line 17
    .line 18
    return-object p1
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
