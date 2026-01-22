.class public final Liir;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:J

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Liiv;J)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Liir;->b:Ljava/lang/Object;

    iput-wide p2, p0, Liir;->a:J

    iput-object p1, p0, Liir;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lijj;J)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liir;->b:Ljava/lang/Object;

    iput-wide p2, p0, Liir;->a:J

    const/4 p1, 0x0

    iput-object p1, p0, Liir;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;JLjava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liir;->b:Ljava/lang/Object;

    iput-wide p2, p0, Liir;->a:J

    iput-object p4, p0, Liir;->c:Ljava/lang/Object;

    return-void
.end method
