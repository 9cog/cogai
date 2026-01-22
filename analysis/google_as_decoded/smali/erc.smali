.class public final Lerc;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:I

.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(IILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lerc;->b:I

    iput p2, p0, Lerc;->c:I

    iput-object p3, p0, Lerc;->d:Ljava/lang/Object;

    iput-object p4, p0, Lerc;->a:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lerc;->d:Ljava/lang/Object;

    iput-object p1, p0, Lerc;->a:Ljava/lang/String;

    iput p2, p0, Lerc;->b:I

    iput p3, p0, Lerc;->c:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lbpy;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lerc;->d:Ljava/lang/Object;

    iput-object p1, p0, Lerc;->a:Ljava/lang/String;

    iput-object p2, p0, Lerc;->e:Ljava/lang/Object;

    const/4 p1, -0x1

    iput p1, p0, Lerc;->b:I

    iput p1, p0, Lerc;->c:I

    return-void
.end method
