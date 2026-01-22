.class public final Liqr;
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
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, Liqq;-><init>(I)V

    .line 7
    .line 8
    .line 9
    const-string v2, "crc32"

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-direct {v0, v2, v1, v3}, Liqt;-><init>(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Liqr;->a:Liqo;

    .line 16
    .line 17
    return-void
    .line 18
.end method
