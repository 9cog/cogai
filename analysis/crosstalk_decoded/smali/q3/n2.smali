.class public final Lq3/n2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:I

.field private final b:Lq3/q2;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lq3/q2;->zza:Lq3/q2;

    iput-object v0, p0, Lq3/n2;->b:Lq3/q2;

    return-void
.end method


# virtual methods
.method public final a(I)Lq3/n2;
    .locals 0

    iput p1, p0, Lq3/n2;->a:I

    return-object p0
.end method

.method public final b()Lq3/r2;
    .locals 3

    new-instance v0, Lq3/m2;

    iget v1, p0, Lq3/n2;->a:I

    iget-object v2, p0, Lq3/n2;->b:Lq3/q2;

    invoke-direct {v0, v1, v2}, Lq3/m2;-><init>(ILq3/q2;)V

    return-object v0
.end method
