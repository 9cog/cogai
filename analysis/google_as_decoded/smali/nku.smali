.class public final Lnku;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lnkv;->a:Lnkv;

    iget-boolean v0, v0, Lnkv;->b:Z

    iput-boolean v0, p0, Lnku;->a:Z

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lnku;->a:Z

    return-void
.end method


# virtual methods
.method public final a()Lnkv;
    .locals 1

    .line 1
    new-instance v0, Lnkv;

    .line 2
    .line 3
    iget-boolean p0, p0, Lnku;->a:Z

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lnkv;-><init>(Z)V

    .line 6
    .line 7
    .line 8
    return-object v0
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

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lnku;->a:Z

    .line 3
    .line 4
    return-void
    .line 5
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
