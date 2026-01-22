.class public final Lhmf;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:I

.field public final b:Z

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILbcp;Lbcl;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lhmf;->a:I

    iput-object p2, p0, Lhmf;->c:Ljava/lang/Object;

    iput-object p3, p0, Lhmf;->d:Ljava/lang/Object;

    iput-boolean p4, p0, Lhmf;->b:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string p2, "com.google.android.gms"

    iput-object p2, p0, Lhmf;->d:Ljava/lang/Object;

    iput-object p1, p0, Lhmf;->c:Ljava/lang/Object;

    const/16 p1, 0x1081

    iput p1, p0, Lhmf;->a:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Lhmf;->b:Z

    return-void
.end method
