.class public final Lr3/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:I

.field private final b:Lr3/i;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lr3/i;->zza:Lr3/i;

    iput-object v0, p0, Lr3/f;->b:Lr3/i;

    return-void
.end method


# virtual methods
.method public final a(I)Lr3/f;
    .locals 0

    iput p1, p0, Lr3/f;->a:I

    return-object p0
.end method

.method public final b()Lr3/j;
    .locals 3

    new-instance v0, Lr3/e;

    iget v1, p0, Lr3/f;->a:I

    iget-object v2, p0, Lr3/f;->b:Lr3/i;

    invoke-direct {v0, v1, v2}, Lr3/e;-><init>(ILr3/i;)V

    return-object v0
.end method
