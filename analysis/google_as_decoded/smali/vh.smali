.class public final Lvh;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Z

.field public final d:I

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(IZLjava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lvh;->b:I

    iput-boolean p2, p0, Lvh;->c:Z

    iput-object p3, p0, Lvh;->e:Ljava/lang/Object;

    iput p4, p0, Lvh;->a:I

    iput p5, p0, Lvh;->d:I

    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;IIZI)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lwl;->s(Ljava/lang/Object;)V

    iput-object p1, p0, Lvh;->e:Ljava/lang/Object;

    iput p2, p0, Lvh;->a:I

    iput p3, p0, Lvh;->b:I

    iput-boolean p4, p0, Lvh;->c:Z

    iput p5, p0, Lvh;->d:I

    return-void
.end method
