.class public final Liqp;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Liqo;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Liqt;

    .line 2
    .line 3
    new-instance v1, Liqq;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, v2}, Liqq;-><init>(I)V

    .line 7
    .line 8
    .line 9
    const-string v3, "adler32"

    .line 10
    .line 11
    invoke-direct {v0, v3, v1, v2}, Liqt;-><init>(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Liqp;->a:Liqo;

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method
